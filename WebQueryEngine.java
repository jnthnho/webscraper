package assignment;

import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

/**
 * A query engine which holds an underlying web index and can answer textual
 * queries with a
 * collection of relevant pages.
 *
 */
public class WebQueryEngine {
    /**
     * Returns a WebQueryEngine that uses the given Index to constructe answers to
     * queries.
     *
     * @param index The WebIndex this WebQueryEngine should use.
     * @return A WebQueryEngine ready to be queried.
     */

    static WebIndex webindex;

    public WebQueryEngine(WebIndex index) {
        webindex = index;
    }

    public static WebQueryEngine fromIndex(WebIndex index) {
        // might be wrong idk
        // TODO: huh??
        return new WebQueryEngine(index);
    }

    /**
     * Returns a Collection of URLs (as Strings) of web pages satisfying the query
     * expression.
     *
     * @param query A query expression.
     * @return A collection of web pages satisfying the query.
     */
    public Collection<Page> query(String query) { // raw thing

        if (query.isEmpty()) {
            Set<URL> urls = webindex.getAllUrls();
            Set<Page> allPages = new HashSet<>();
            Page page;
            for (URL url : urls) {
                page = new Page(url);
                allPages.add(page);
            }
            return allPages;
        }
        query = query.toLowerCase();

        // System.out.println(webindex.getMap().keySet());
        // System.out.println(webindex.numURLS());

        Queue<ArrayList<String>> rpn = makeRPN(query);

        // System.out.println("RPN: " + rpn);

        Stack<Set<URL>> night = new Stack<>();
        // System.out.println(night.size());

        Set<URL> one;
        Set<URL> two;
        ArrayList<String> huan;

        while (!rpn.isEmpty()) {

            huan = rpn.poll();

            if (huan.size() == 1) {

                if (!isOperator(huan.get(0))) {
                    night.add(simpleQuery(huan.get(0)));
                    // System.out.println("Adding " + simpleQuery(huan.get(0)).size());
                } else {
                    // System.out.println(night.size());

                    // one = new HashSet<>(night.pop());
                    // two = new HashSet<>(night.pop());

                    try {
                        one = new HashSet<>(night.pop());
                    } catch (Exception e) {
                        one = new HashSet<>();
                    }

                    try {
                        two = new HashSet<>(night.pop());
                    } catch (Exception e) {
                        two = new HashSet<>();
                    }

                    if (huan.get(0).equals("&")) {
                        if (one == null || two == null) {
                            night.add(new HashSet<URL>());
                        } else {
                            one.retainAll(two);
                            night.add(one);
                        }
                    } else if (huan.get(0).equals("|")) {
                        if (one.isEmpty() && two.isEmpty()) {
                            night.add(new HashSet<URL>());
                        } else if (!two.isEmpty() && one.isEmpty()) {
                            // System.out.println("ONE IS NULL");
                            night.add(two);
                        } else if (!one.isEmpty() && two.isEmpty()) {
                            // System.out.println("TWO IS NULL");
                            night.add(one);
                        } else {
                            one.addAll(two);
                            night.add(one);
                        }
                    }
                }
            } else {
                night.add(phraseQuery(huan));
            }
        }

        while (night.size() > 1) {
            // one = new HashSet<>(night.pop());
            // two = new HashSet<>(night.pop());
            try {
                one = new HashSet<>(night.pop());
            } catch (Exception e) {
                one = new HashSet<>();
            }

            try {
                two = new HashSet<>(night.pop());
            } catch (Exception e) {
                two = new HashSet<>();
            }
            if (one.isEmpty() || two.isEmpty()) {
                night.add(new HashSet<URL>());
            } else {
                one.retainAll(two);
                night.add(one);
            }
        }

        // now night has one thing in it
        // Set<URL> converting = new HashSet<>(night.pop());
        Set<URL> converting = new HashSet<>();
            try {
                converting = new HashSet<>(night.pop());
            } catch (Exception e) {
                converting = new HashSet<>();
            }
        Set<Page> allPages = new HashSet<>();
        Page page;
        if (converting.isEmpty()) {
            return allPages;
        }
        for (URL url : converting) {
            page = new Page(url);
            allPages.add(page);
        }

        // System.out.println("Number of links: " + allPages.size());
        return allPages;
    }

    private Set<URL> phraseQuery(List<String> words) {

        Set<URL> urls = new HashSet<>();

        Map<URL, Set<Integer>> pen1 = webindex.getAll(words.get(0));
        if (pen1 == null) {
            return new HashSet<URL>();
        }
        Set<URL> happiness = pen1.keySet();
        // List<String> words2 = words.subList(1, words.size());
        List<Map<URL, Set<Integer>>> facku = new ArrayList<>();
        Map<URL, Set<Integer>> map = new HashMap<URL, Set<Integer>>();
        Set<URL> set = new HashSet<>();
        Map<URL, Set<Integer>> map1 = new HashMap<>();
        Map<URL, Set<Integer>> map2 = new HashMap<>();
        Set<Integer> int1 = new HashSet<>();
        Set<Integer> int2 = new HashSet<>();

        for (String word : words) {
            map = webindex.getAll(word); // all urls and ints

            if (map == null) {
                return new HashSet<URL>();
            }

            Map<URL, Set<Integer>> mapCopy = new HashMap<>();

            for (URL snoopy : map.keySet()) {

                mapCopy.put(snoopy, new HashSet<>(map.get(snoopy)));

            }

            facku.add(mapCopy); // list of all urls and ints

            set = map.keySet(); // all urls
            happiness.retainAll(set); // only urls
        }

        for (URL url : happiness) {
            // boolean valid = true;

            for (int i = 0; i < words.size() - 1; i++) { // for each word

                map1 = facku.get(i);
                map2 = facku.get(i + 1);

                int1 = map1.get(url);
                int2 = map2.get(url);

                Set<Integer> int3 = new HashSet<Integer>();
                Set<Integer> int4 = new HashSet<Integer>();

                for (int losing : int1) {
                    if (!int2.contains(losing + 1)) {
                        int4.add(losing);
                    } else {
                        int3.add(losing + 1);
                    }
                }

                int1.removeAll(int4);
                int2.clear();

                for (int ugh : int3) {
                    int2.add(ugh);
                }

            }

            Map<URL, Set<Integer>> mappy = facku.get(words.size() - 1);
            Set<Integer> lastInt = mappy.get(url);

            if (!lastInt.isEmpty()) {
                // Page page = new Page(url);
                urls.add(url);
            }
        }

        return urls;

    }

    private Set<URL> simpleQuery(String word) {
        // Set<Page> pager = new HashSet<>();
        if (word.startsWith("!")) {
            Set<URL> allUrls = new HashSet<>();
            allUrls.addAll(webindex.getAllUrls());
            // System.out.println("TOTAL SIZE: " + allUrls.size());
            String newWord = changeSize(word, 1);
            // System.out.println("HI: " + newWord);

            Map<URL, Set<Integer>> map = webindex.getAll(newWord);
            if (map == null) {
                return allUrls;
            }
            Set<URL> ohmygod = map.keySet();

            // System.out.println("All URLS: " + allUrls.size());
            // System.out.println("SIZE TO REMOVE: " + ohmygod.size());
            // allUrls.addAll(ohmygod);
            // System.out.println("NEW All URLS: " + allUrls.size());
            // System.out.println("And size: " + webindex.getAll("and").size());
            // System.out.println("REEEEE: " + allUrls);
            allUrls.removeAll(ohmygod); // might be a url thats in ohmygod that isnt in all urls
            // System.out.println(allUrls.size());
            // System.out.println("what 2: " + ohmygod);
            // System.out.println("what 3: " + allUrls);
            return allUrls;
        }
        Map<URL, Set<Integer>> map = webindex.getAll(word);
        if (map == null) {
            return null;
        }
        Set<URL> ohmygod = map.keySet();
        return ohmygod;
    }

    // private Set<URL> simpleQuery(String word) {
    // if (word.startsWith("!")) {
    // Set<URL> allUrls = new HashSet<>(webindex.getAllUrls());
    // String newWord = changeSize(word, 1);
    // allUrls.removeAll(webindex.getAll(newWord).keySet());
    // return allUrls;
    // }
    // return webindex.getAll(word).keySet();
    // }

    // private void addToList(List<String> strings, String string) {
    // if (!string.equals("")) {
    // strings.add(string);
    // }
    // }

    public Queue<ArrayList<String>> makeRPN(String query) {

        Queue<ArrayList<String>> rpn = new LinkedList<ArrayList<String>>();
        Stack<String> operators = new Stack<>();
        String thisQuery = query;
        thisQuery = removeWhiteSpace(thisQuery);
        String token = "";
        String prevToken = "";
        ArrayList<String> sure;
        String word;
        String uhoh; // can substitute for word

        while (!thisQuery.isBlank()) {

            token = getToken(thisQuery);
            thisQuery = changeSize(thisQuery, token.length());
            thisQuery = removeWhiteSpace(thisQuery);
            // System.out.println("Token: " + token);

            // System.out.println("New This Query: " + thisQuery);

            if (!isIndividual(token) && !token.isEmpty()) { // token is a word
                sure = new ArrayList<>();
                sure.add(token);
                // System.out.println("adding: " + sure);
                rpn.add(sure);
                if (prevToken.equals("\"")||!isIndividual(prevToken) && !prevToken.isEmpty()) {
                    // System.out.println("PrevToken: " + prevToken);
                    // System.out.println("Token: " + token);
                    operators.push("&");
                }
                prevToken = new String(token);
            } else if (token.equals("\"")) {
                sure = new ArrayList<>();
                int count = 0;
                while (!thisQuery.isBlank()) { // wrong !thisQuery.startsWith("\"") !thisQuery.isBlank()
                    word = getToken(thisQuery);
                    if (!word.equals("\"")) {
                        sure.add(word);
                    } else {
                        count++;
                    }
                    thisQuery = changeSize(thisQuery, word.length()); // might be diff
                    thisQuery = removeWhiteSpace(thisQuery);
                    if (count == 1) {
                        break;
                    }
                }

                // thisQuery = changeSize(thisQuery, 1);
                // thisQuery = removeWhiteSpace(thisQuery);
                // System.out.println("adding1: " + sure);
                if (sure.size() > 0) {
                    rpn.add(sure);
                }

                prevToken = new String(token);
            } else if (token.equals("(")) { // this bozo
                operators.push(token);
            } else if (token.equals(")")) { // sus case
                while (!operators.peek().equals("(")) {
                    uhoh = operators.pop();
                    sure = new ArrayList<>();
                    sure.add(uhoh);
                    // System.out.println(") adding2: " + sure);
                    rpn.add(sure);
                    prevToken = new String(token);
                }
                // System.out.println("popping: " + operators.peek());
                operators.pop();
            } else if (isOperator(token)) {
                if (token.equals("!")) {
                    token += getToken(thisQuery);
                    // System.out.println("!token: " + token);
                    // System.out.println("This Query before: " + thisQuery);
                    thisQuery = changeSize(thisQuery, token.length() - 1);
                    // System.out.println("This Query after: " + thisQuery);
                    thisQuery = removeWhiteSpace(thisQuery);

                    sure = new ArrayList<>();
                    sure.add(token);
                    // System.out.println("adding3: " + sure);
                    rpn.add(sure);
                    prevToken = new String(token);
                } else {
                    operators.push(token);

                    prevToken = new String(token);
                }
            }
        }

        String remain;
        ArrayList<String> wee;
        while (!operators.isEmpty()) {
            remain = operators.pop();
            wee = new ArrayList<>();
            wee.add(remain);
            // System.out.println("adding: " + wee);
            rpn.add(wee);

            prevToken = new String(token);
        }

        // if (!isIndividual(prevToken) && !prevToken.isEmpty()) {
        //     operators.push("&");
        // }

        return rpn;
    }

    // private Queue<ArrayList<String>> makeRPN(String query) { //change to queue

    // Queue<ArrayList<String>> rpn = new PriorityQueue<ArrayList<String>>();
    // Stack<ArrayList<String>> operators = new Stack<>();
    // String thisQuery = query;
    // // Read token
    // while (!thisQuery.isBlank()) {
    // // Get token, remove token from string including white space in between
    // char[] chars = thisQuery.toCharArray();
    // boolean paren = false;
    // //idk if need
    // switch (chars[0]) {
    // case '"':
    // thisQuery = changeSize(thisQuery, 1);
    // if (thisQuery.contains("\"")){
    // paren = true;
    // }
    // break;
    // case '(': //might need separate case for this
    // thisQuery = changeSize(thisQuery, 1);
    // break;
    // default:
    // break;
    // }
    // if (paren){ //phrase Query
    // ArrayList<String> phraseQuery = new ArrayList<>();

    // while (!thisQuery.startsWith("\"")){
    // String token = getToken(thisQuery);
    // phraseQuery.add(token);
    // thisQuery = changeSize(thisQuery, token.length()); //might be diff
    // thisQuery = removeWhiteSpace(thisQuery);
    // }
    // // try { //idk if u need this -> might j need to classify as a word
    // // thisQuery = thisQuery.substring(1);
    // // thisQuery = removeWhiteSpace(thisQuery);
    // // } catch (Exception e) {
    // // System.err.println("This Query Is Not Valid");
    // // }

    // thisQuery = changeSize(thisQuery, 1);
    // thisQuery = removeWhiteSpace(thisQuery);

    // rpn.add(phraseQuery);

    // } else { //idk what to do if parentheses
    // //regular words
    // ArrayList<String> regularQuery = new ArrayList<String>();

    // String token = getToken(thisQuery);
    // regularQuery.add(token);
    // if (isOperator(token)){ //idk if this goes here
    // operators.add(regularQuery);
    // } else {
    // rpn.add(regularQuery);
    // }
    // thisQuery = changeSize(thisQuery, token.length());
    // thisQuery = removeWhiteSpace(thisQuery);
    // }
    // }
    // while (!operators.empty()){ //is this right
    // rpn.add(operators.pop());
    // }
    // return rpn;
    // }

    public String changeSize(String query, int length) {
        try {
            return query.substring(length);
        } catch (Exception e) {
            return "";
        }
    }

    // might need to change for punctuation
    public String getToken(String string) {
        String returned = "";
        // System.out.println("Length: " + returned.length());
        char character;
        for (int i = 0; i < string.length(); i++) { // char character : chars
            character = string.charAt(i);
            // System.out.println("Character: " + character);
            if (character != ' ') {
                if (isIndividual(character)) { // not a letter

                    if (returned.length() != 0) {
                        break;
                    }
                    returned += character;
                    // System.out.println("Returned: " + returned);
                    break;
                }
                returned += character;
            } else {
                break;
            }
        }

        // check last tokens
        // might need to account for if the beginning starts with punctuation
        while (!isOperator(returned) && ifEndsInPunctuation(returned)) {
            returned = removeLast(returned);
        }
        return returned;
    }

    private boolean isIndividual(String string) {
        return string.equals("!") || string.equals("&") || string.equals("|") || string.equals("\"")
                || string.equals("(") || string.equals(")");
    }

    private boolean isIndividual(char character) {
        return character == '!' || character == '&' || character == '|' || character == '"' || character == '('
                || character == ')';
    }

    private boolean isOperator(String string) {
        return string.equals("!") || string.equals("&") || string.equals("|");
    }

    // private boolean isOperator(char string){
    // return string==("!")||string==("&")||string==("|");
    // }

    private String removeLast(String string) {
        try {
            return string.substring(0, string.length() - 1);
        } catch (Exception e) {
            return "";
        }
    }

    private boolean ifEndsInPunctuation(String string) {
        if (string.equals("")) {
            return false;
        }

        char character = string.charAt(string.length() - 1);
        return !(Character.isLetterOrDigit(character) || character == '"' || character == '(' || character == ')'); //
    }

    public String removeWhiteSpace(String string) {
        String newString = string;
        while (newString.startsWith(" ")) { // may j be space
            newString = newString.substring(1); // newString.length()>0 && ||!(isOperator(newString.substring(0,1)) &&
                                                // Character.isLetterOrDigit(newString.charAt(0))))
        }
        return newString;
    }

    // public static void main(String[] args) {
    //     WebQueryEngine wqe = new WebQueryEngine(webindex);
    //     String thisQuery = " (asdkl | !hello) ";
    //     System.out.println(thisQuery);

    //     System.out.println(wqe.makeRPN(thisQuery));
    // }
}
