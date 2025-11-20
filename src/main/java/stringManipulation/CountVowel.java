package stringManipulation;

import java.util.*;
import java.lang.*;
public class CountVowel {
    public static void countVowel() {
        //char[] vowelArray = "aeiou".toCharArray();
        String string = "bzecaz8*", vocale = "aeiou";
        //char[] charArray = string.toCharArray();
        int count = 0;
        char a = 'c', b = 'c';
        for ( int j = 0 ; j<string.length() ; j++ ) {
            a = string.charAt(j);
            for ( int r = 0 ; r<vocale.length() ; r++ ) {
                b = vocale.charAt(r);
                System.out.println(a + b);
                if( a ==b ) {
                    count ++;
                }
            }
        }
        System.out.println(count);
    }
}