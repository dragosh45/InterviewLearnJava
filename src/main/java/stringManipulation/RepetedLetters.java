//prints the most word that has the most repetead letters
// uses HashMap, iteration over hashmap , .Entry, .next() , pair  , string.split,
//stringManipulation.RepetedLetters.repetedLetters();

package stringManipulation;

import java.util.*;
import java.lang.*;
public class RepetedLetters {
    public static void repetedLetters() {
        String string = "Today, is the greatest day eeeeever!", word="", maxWord="";
        HashMap<Character,Integer> map = new HashMap<Character,Integer>();
        String[] splitString = string.split(" ");
        int i,j,max = 0,maxMax = 0,value;
        char c = 'c';
        i=0;
        while(i<splitString.length) {
            word = splitString[i];
            for(j=0;j<word.length();j++) {
                c = word.charAt(j);
                if(map.containsKey(c)) {
                    map.put(c, map.get(c) + 1);
                } else {
                    map.put(c,1);
                }
            }

            Iterator iter = map.entrySet().iterator();
            while (iter.hasNext()) {
                HashMap.Entry pair = (HashMap.Entry)iter.next();
                value = (int)pair.getValue();
                if (value > max) {
                    max = value;
                }
            }
            if(max > maxMax) {
                maxMax = max;
                maxWord = word;
            }
            map = new HashMap<Character,Integer>();
            i++;
        }
        System.out.println(maxMax);
        System.out.println(maxWord);
    }
}