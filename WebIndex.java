package assignment;

import java.net.URL;
//import java.net.URLClassLoader;  
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * A web-index which efficiently stores information about pages. Serialization
 * is done automatically
 * via the superclass "Index" and Java's Serializable interface.
 *
 * TODO: Implement this!
 */
public class WebIndex extends Index {
    /**
     * Needed for Serialization (provided by Index) - don't remove this!
     */
    private static final long serialVersionUID = 1L;

    // Implement all of this! You may choose your own data structures and
    // internal APIs.
    // You should not need to worry about serialization (just make any other data
    // structures you use
    // here also serializable - the Java standard library data structures already
    // are, for example).

    // Data structures to store the index
    private Map<String, HashMap<URL, Set<Integer>>> bingBong; // "bing bong"
    private Set<URL> allURLS;
    public Set<String> allWords;
    // int count = 0;

    public WebIndex() {
        bingBong = new HashMap<>();
        allURLS = new HashSet<URL>();
        allWords = new HashSet<>();
        // count = 0;
    }

    public void add(String word, URL url, int index) {
        if (word == null || url == null || word.equals("")) {
            return;
        }
        allWords.add(word);

        // if (url != null){
        //     allURLS.add(url);
        // }
        word = word.toLowerCase();

        if (bingBong.containsKey(word)) {
            HashMap<URL, Set<Integer>> joey = bingBong.get(word);

            if (joey.containsKey(url)) { //url exists with the word
               
                Set<Integer> nums = joey.get(url);

                if (!nums.contains(index)) 
                    nums.add(index); //add the index
                return;

            } else { //url doesn't exist
                Set<Integer> nums = new HashSet<>();
                nums.add(index);
                joey.put(url, nums);
                // if (word.equals("the")){
                //     System.out.println("URL: " + url);
                //     count++;
                //     System.out.println("Count: " + count);
                // }
                return;
            }

        } else { //word doesn't exist
            HashMap<URL, Set<Integer>> urlnums = new HashMap<>(); // hashset
            Set<Integer> nums = new HashSet<>();
            // System.out.println("ADDING WORD: " + word);
            nums.add(index);
            urlnums.put(url, nums);
            bingBong.put(word, urlnums);
            // if (word.equals("the")){
            //     System.out.println("URL: " + url);
            //     count++;
            //     System.out.println("Count: " + count);
            // }
        }
    }

    public Map<URL, Set<Integer>> getAll(String word) {
        return bingBong.get(word);
    }

    public Map<String, HashMap<URL, Set<Integer>>> getMap(){
        return bingBong;
    }

    public Set<URL> getAllUrls(){
        return allURLS;
    }

    public int numURLS(){
        return allURLS.size();
    }

    public void addURL(URL url){
        allURLS.add(url);
    }
}
