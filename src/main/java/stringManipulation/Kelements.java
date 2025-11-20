//checks for specific number of letters to be in the string . ex: 2aabbacbaa 2 distinct letters must be in the string
// meaning a and b in aabba
//or : return a list with substrings that have only k elements   from a string
//System.out.println(stringManipulation.Kelements.KUniqueCharacters("2aabbacbaa"));

package stringManipulation;

import java.util.*;

public class Kelements {
    public static String KUniqueCharacters(String str) {
        int i = 1, n = 0;
        int k = Integer.parseInt(String.valueOf(str.charAt(0)));
        String subString = "";
        char c = 'c';
        ArrayList<String> list = new ArrayList<String>();
        while(i<str.length()) {
            c = str.charAt(i);
            if(subString.indexOf(c)!=-1){ // not found
                n++;
                System.out.println(n);
            }
            i++;
            System.out.println(subString);
            subString = subString + c;
            if(n > k) {
                System.out.println(subString + "this");
                list.add(subString);
                subString = "";
                n = 0;
            }
        }
        return list.toString();
    }
}