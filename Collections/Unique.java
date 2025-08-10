package Collections;

import java.util.HashSet;

public class Unique {
    public static void main(String[] args) {
        HashSet<Character> uniqueChars = new HashSet<>();
        String st = "Java is a Good Programming Language";

        for (int i = 0; i < st.length(); i++) {
            char ch = st.charAt(i);
            if (uniqueChars.add(ch)) { // add returns true if the character was not already present
                System.out.println(ch);
            }
        }
    }
}
