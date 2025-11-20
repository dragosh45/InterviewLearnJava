package stringManipulation;
// Prints the shortest windows substring , ex from string prepbytes and  pyte prints pbyte
//TODO -> look onto
//stringManipulation.WindowSubstring.showShortest();

import java.util.*;
import java.lang.*;
public class WindowSubstring {
    public static void showShortest(){
        HashMap<Integer,HashSet<Character>> map = new HashMap<Integer,HashSet<Character>>();
        String stringN = "aaffhkksemckelloe";
        String stringK = "cel";
        String subString = "";
        String shortest = "sht";
        int lN = stringN.length(), lK = stringK.length();
        int i = 0, j = lK;
        ArrayList<String> stringList = new ArrayList<String>();
        HashSet<Character> set = new HashSet<Character>();
        boolean check = true;
        while(j < lN ){
            while (i < lN - (j -1) ){
                subString = stringN.substring(i,i+j);
                System.out.println(subString);
                i++;
                for(int y=0;y<subString.length();y++) {
                    set.add(subString.charAt(y));
                }
                System.out.println("THIS SET :   : " + set.toString());
                for(int y=0;y<stringK.length();y++) {
                    if(set.contains(stringK.charAt(y)) == false) {
                        check = false;
                    }
                }
                if(check == true) {
                    System.out.println("WTF---------------------- : " + subString);
                    shortest = subString;
                    j = 1000;
                    i = 1000;
                    //break;
                } else {
                    check = true;
                }
                //stringList.add(subString);
            }
            System.out.println("THIS SET :   : " + set.toString());
            map.put(j,set);
            i = 0;
            j++;
            //stringList = new ArrayList<String>();
            set = new HashSet<Character>();
        }
        int min = 10000;
        String inString = "in";
        Iterator iter = map.entrySet().iterator();
        while (iter.hasNext()) {
            check = false;
            HashMap.Entry pair = (HashMap.Entry)iter.next();
            System.out.println("CHAR NUMBER: " + pair.getKey());
            HashSet<Character> mySet = (HashSet<Character>) pair.getValue();
            System.out.println(mySet.toString());
            for(int y=0;y<stringK.length();y++) {
                if(mySet.contains(stringK.charAt(y)) == false) {
                    check = false;
                }
            }
            if(check == true) {
                System.out.println("TRUE SHORTEST ::::::**::" + mySet.toString());
            }
        }
        System.out.println("SHORTEST IS: " + shortest);
    }
}
