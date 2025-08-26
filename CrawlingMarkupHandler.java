package assignment;

import java.util.*;
import java.io.File;
import java.net.*;
import org.attoparser.simple.*;

/**
 * A markup handler which is called by the Attoparser markup parser as it parses
 * the input;
 * responsible for building the actual web index.
 *
 * TODO: Implement this!
 */

// string -> URI -> URL somewhere
// punctuation = not letter or number
// note/text is not 2 tokens
// drop leading and drop ending punctuation
// arraylist of strings for entire webpage
// bob. should work, but return nothing
public class CrawlingMarkupHandler extends AbstractSimpleMarkupHandler {

    // all the urls we've gone to
    Set<String> visitedURLs = new HashSet<>();
    List<URL> newURLs;
    WebIndex webIndex;
    List<String> stringElements;
    URL current;
    URL current2;
    // boolean read;
    int count;
    int test = 1;
    int wordCount;
    // String thisElementName;


    public CrawlingMarkupHandler() {
        // update later if needed
        // idk if should do here -> maybe should do for open document start
        newURLs = new ArrayList<URL>();
        webIndex = new WebIndex();
        test = 1;
        count = 0;
        wordCount = 0;
        // read = false;
    }

    /**
     * This method returns the complete index that has been crawled thus far when
     * called.
     */
    public Index getIndex() {
        // TODO: Implement this!
        return webIndex;
    }

    /**
     * This method returns any new URLs found to the Crawler; upon being called, the
     * set of new URLs
     * should be cleared.
     */
    public List<URL> newURLs() {
        // TODO: Implement this!
        // every link thats in a website that we havent gone to
        // need to reset newURLs
        return newURLs;
    }

    /**
     * These are some of the methods from AbstractSimpleMarkupHandler.
     * All of its method implementations are NoOps, so we've added some things
     * to do; please remove all the extra printing before you turn in your code.
     *
     * Note: each of these methods defines a line and col param, but you probably
     * don't need those values. You can look at the documentation for the
     * superclass to see all of the handler methods.
     */

    /**
     * Called when the parser first starts reading a document.
     * 
     * @param startTimeNanos the current time (in nanoseconds) when parsing starts
     * @param line           the line of the document where parsing starts
     * @param col            the column of the document where parsing starts
     */
    public void handleDocumentStart(long startTimeNanos, int line, int col) {
        // TODO: Implement this.
        // System.out.println("Start of document");
        // webIndex.addURL(current);
        newURLs = new ArrayList<URL>();
        // System.out.println("current: " + current);
        // need to update URL
        count = 0;
        wordCount = 0;
        // read = false;
        try {
            visitedURLs.add(makeURL(current, current.toString()).toString());
            current2 = makeURL(current, current.toString());
            webIndex.addURL(current2);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        // System.out.println(test + " " + current);
    }

    /**
     * Called when the parser finishes reading a document.
     * 
     * @param endTimeNanos   the current time (in nanoseconds) when parsing ends
     * @param totalTimeNanos the difference between current times at the start
     *                       and end of parsing
     * @param line           the line of the document where parsing ends
     * @param col            the column of the document where the parsing ends
     */
    public void handleDocumentEnd(long endTimeNanos, long totalTimeNanos, int line, int col) {
        // TODO: Implement this.
        // System.out.println("End of document");
        // System.out.println(test + " " + current);
        // if(test == 1) {
        //     System.out.println(webIndex.getMap().keySet());
        // }
        // System.out.println("what the hell: " + webIndex.getAll("the").size());
        test++;
    }

    /**
     * Called at the start of any tag.
     * 
     * @param elementName the element name (such as "div")
     * @param attributes  the element attributes map, or null if it has no
     *                    attributes
     * @param line        the line in the document where this elements appears
     * @param col         the column in the document where this element appears
     */
    public void handleOpenElement(String elementName, Map<String, String> attributes, int line, int col) {

        stringElements = new ArrayList<String>();
        if (elementName.equalsIgnoreCase("a")) {
            String linkName = attributes.get("href"); // capital href
            if (linkName == null) {
                linkName = attributes.get("HREF");
            }
            if (!endWith(linkName, ".html")) { // && !endWith(linkName2, ".html")
                return;
            }
            URL link;
            try {
                link = makeURL(current, linkName);
                File file = new File(link.getPath());
                String linkString = link.toString();
                if (!visitedURLs.contains(linkString) && linkString.endsWith(".html") && file.exists()) { //might need to make it so all the sites u add in the new urls before are not counted
                    visitedURLs.add(link.toString());
                    newURLs.add(link);
                }
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
            // read = false;

            // // might be something wrong with this
            // // link = okThen.toURL();
            // // check if in visited urls, if no, then add
            // System.out.println("Current: " + current);
            // System.out.println("NEW LINK: " + link);
            // File file = new File(link.getPath());
            // // String path = "file://localhost"+okThen.getPath();
            // if (!visitedURLs.contains(link) && link.toString().endsWith(".html") && file.exists()) { // need to check if
            //                                                                                          // link is valid
            //     System.out.println("ADDING URL IN DOCUMENT");
            //     newURLs.add(link);
            //     // System.out.println("New link: " + link);
            // } else { // get rid of later
            //     System.out.println("SAME LINK BOZO");
            //     // newURLs.remove(link); //should we remove this
            // }
            return;
        }

        // if (!elementName.equals("html") && !elementName.equals("script") && !elementName.equals("style") && !elementName.equals("meta")) { //!elementName.equals("html") && 
        //     // html script and style
        //     // handle text wont do anything for this element
        //     // read = true;
        //     count++;
        //     return;
        // }
        //count = 1;
        if (elementName.equalsIgnoreCase("script") || elementName.equalsIgnoreCase("style")) { //!elementName.equals("html") && 
            // html script and style
            // handle text wont do anything for this element
            // read = false;
            count++;
            return;
        }
        // read = true;
    }

    private URL makeURL(URL url, String string) throws MalformedURLException {
        URL editedURL;
        if (!string.toString().contains("#")) {
            editedURL = URI.create(url.toString()).resolve(string).normalize().toURL();
        } else {
            editedURL = URI.create(url.toString()).resolve(string.substring(0, string.indexOf("#"))).normalize()
                    .toURL();
        }   
        string = editedURL.toString();
        //System.out.println(url.toString().contains("?"));
        if (!string.toString().contains("?")) {
            editedURL = URI.create(editedURL.toString()).resolve(string).normalize().toURL();
        } else {
            editedURL = URI.create(editedURL.toString()).resolve(string.substring(0, string.indexOf("?"))).normalize()
                    .toURL();
        }
        return editedURL;
    }

    private boolean endWith(String word, String ending) {
        if (word == null) {
            return false;
        }
        return word.endsWith(ending);
    }

    /**
     * Called at the end of any tag.
     * 
     * @param elementName the element name (such as "div").
     * @param line        the line in the document where this elements appears.
     * @param col         the column in the document where this e   lement appears.
     */
    public void handleCloseElement(String elementName, int line, int col) {
        // TODO: Implement this.
        // System.out.println("End element:   " + elementName);
        // read = false;
        if (elementName.equalsIgnoreCase("script") || elementName.equalsIgnoreCase("style")) { //!elementName.equals("html") && 
            // html script and style
            // handle text wont do anything for this element
            // read = false;
            count--;
            return;
        }
    }

    /**
     * Called whenever characters are found inside a tag. Note that the parser is
     * not
     * required to return all characters in the tag in a single chunk. Whitespace is
     * also returned as characters.
     * 
     * @param ch     buffer containing characters; do not modify this buffer
     * @param start  location of 1st character in ch
     * @param length number of characters in ch
     */
    public void handleText(char[] character, int start, int length, int line, int col) {
        // TODO: Implement this.
        // if(test == 1) {
        //     System.out.println("HELLO???");
        //     for(int i = 0; i < character.length; i++) {
        //         System.out.println(character[i]);
        //     }
        // }
        // System.out.println("ORIGINAL CHARS :");
        // for(int i = start; i < start+length+1; i++) {
        //         System.out.print(character[i]);
        //     }
        //     System.out.println();
        if (count!=0) { //!read count > 0 //this is wrong
            // System.out.println("Not running handleText");
            // System.out.println("Wrong string:" + charToString(character));
            // System.out.println("Element Name: " + thisElementName);
            // System.out.println("WE NOT RUNNING BABY");
            return;
        }
        // if(test == 1) {
        //     System.out.println("HELLO???");
        //     for(int i = start; i <= start+length; i++) {
        //         System.out.println(character[i]);
        //     }
        // }

        // System.out.println("Characters:    \"");

        // look for certain tags
        // if its words, then add to the hashmap
        // if its a url, put in newurls

        // for (int i = start; i < start + length; i++) {
        // // Instead of printing raw whitespace, we're escaping it
        // switch (character[i]) {
        // case '\\':
        // System.out.print("\\\\");
        // break;
        // case '"':
        // System.out.print("\\\"");
        // break;
        // case '\n':
        // System.out.print("\\n");
        // ;
        // case '\r':
        // System.out.print("\\r");
        // break;
        // case '\t':
        // System.out.print("\\t");
        // break;
        // default:
        // System.out.print(character[i]);
        // break;
        // }
        // }
        // System.out.print("\"\n");
        // for(int i = start; i < start+length; i++) {
        //     System.out.print(character[i]);
        // }
        // System.out.println("done!");

        stringElements = charToString(character,start,length);
        // if(test == 1) {
        //     System.out.println("HELLO: " + stringElements);
        // }
        // System.out.println("FROM CHARTOSTRING: " + stringElements);

        for (int i = 0; i < stringElements.size(); i++) {
            webIndex.add(stringElements.get(i), current2, wordCount++); //toLowerCase
            //wordCount++
        }
    }

    public List<String> charToString(char[] bob, int start, int length) { //somethings wrong with this for sure
        List<String> weeee = new ArrayList<String>();
        // String billy = "";
        char joe;
        StringBuilder stringBuilder = new StringBuilder();
        String word = "";
        for (int i = start; i < start + length+1 ; i++) {

            joe = bob[i];
            // if(test == 1)

            if (Character.isLetter(joe) || Character.isDigit(joe) || joe == '\'' || joe == '-') { // if ascii
                // billy += joe;
                stringBuilder.append(joe);
                //System.out.println(billy);
            } else {
                word = stringBuilder.toString();
                if (!word.equals("")) {
                    weeee.add(word);
                    // System.out.println("ADDING WORD: " + word);
                    word = "";
                }
                stringBuilder.setLength(0);
            }
        }

        if (!word.equals("")) {
            weeee.add(word);
            // System.out.println("ADDING WORD: " + word);
        }
        // if(test == 1) {
        //     System.out.println(weeee);
        // }
        return weeee;
    }

}
