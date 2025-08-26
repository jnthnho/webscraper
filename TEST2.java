package assignment;

public class TEST2 {

    public static void main(String[] args) {

        WebCrawler crawl = new WebCrawler();
        CrawlingMarkupHandler handler = new CrawlingMarkupHandler();
        // handler.read = true;
        char[] bob = "Hello my name is BILLY MOTHERFUCKIN BOB JOE. HIHIHIHHI we woo, my eqciuhiu it sucks out here being a fuckin rat ass bozo ".toCharArray();
        handler.handleText(bob, 5, 25, 0, 0);
        char[] joe = " Hello my name is BILLY MOTHERFUCKIN BOB JOE. HIHIHIHHI we woo, my eqciuhiu it sucks out here being a fuckin rat ass bozo ".toCharArray();
        handler.handleText(joe, 0, bob.length-1, 0, 0);
      //  handler.charToString(bob);
        
    }

}
