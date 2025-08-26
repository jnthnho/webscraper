package assignment;

import java.io.IOException;

public class TEST { //why is it in all caps bruh

    public static void main(String[] args) throws IOException {
        
        WebQueryEngine web = new WebQueryEngine(null);
        System.out.println("Running test");
        // System.out.println("Token: " + web.getToken("and\""));
        // System.out.println(web.makeRPN("fuck"));
        // System.out.println("Token FUCK: " + web.getToken("fuck"));
        // System.out.println("Token1: " + web.getToken("("));

        // System.out.println("Token hi: " + web.getToken("\"hi\""));

        // String thisQuery = "(love & and)";
        System.out.println(web.makeRPN(" ( \"They\" & !and ) ")); 

        System.out.println(web.makeRPN(" \" the \" ( to & from ) "));

        // System.out.println(web.makeRPN("! hi"));
        // System.out.println(web.makeRPN("! hi"));
        // System.out.println(web.makeRPN("love and"));
        // System.out.println(web.makeRPN(" \"I am\" "));
        // System.out.println(web.makeRPN("(love & and)"));

        // String token = web.getToken(thisQuery); //(
        // System.out.println("(: " + token);
        // System.out.println("( length: " + token.length());
        // thisQuery = web.changeSize(thisQuery, token.length());
        // thisQuery = web.removeWhiteSpace(thisQuery);
        // System.out.println("thisQuery: " + thisQuery + "\n\n");
        
        // token = web.getToken(thisQuery); //love
        // System.out.println("love: " + token);
        // System.out.println("love length: " + token.length());
        // thisQuery = web.changeSize(thisQuery, token.length());
        // thisQuery = web.removeWhiteSpace(thisQuery);
        // System.out.println("thisQuery: " + thisQuery + "\n\n");

        // token = web.getToken(thisQuery); 
        // System.out.println("&: " + token);
        // System.out.println("& length: " + token.length());
        // thisQuery = web.changeSize(thisQuery, token.length());
        // thisQuery = web.removeWhiteSpace(thisQuery);
        // System.out.println("thisQuery: " + thisQuery + "\n\n");

        // token = web.getToken(thisQuery); 
        // System.out.println("and: " + token);
        // System.out.println("and length: " + token.length());
        // thisQuery = web.changeSize(thisQuery, token.length());
        // thisQuery = web.removeWhiteSpace(thisQuery);
        // System.out.println("thisQuery: " + thisQuery + "\n\n");

        // token = web.getToken(thisQuery);
        // System.out.println("): " + token);
        // System.out.println(") length: " + token.length());
        // thisQuery = web.changeSize(thisQuery, token.length());
        // thisQuery = web.removeWhiteSpace(thisQuery);
        // System.out.println("thisQuery: " + thisQuery + "\n\n");

    }
}
