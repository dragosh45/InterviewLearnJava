//check if numbers in an array give 0 by subtracting from the last index index-1
//intManipulation.ArrayAddition.arrayAddition();

package intManipulation;

import java.util.*;
import java.io.*;
public class ArrayAddition {
    public static void arrayAddition() {
        int[] arr = new int[]{54,49,1,0,7,4};
        Arrays.sort(arr);
        ArrayList<Integer> arrList = new ArrayList<Integer>();
        int i,max;
        String check = "false";
        for(i=0;i<arr.length;i++) {
            arrList.add(arr[i]);
        }
        max = arrList.get(arrList.size()-1);
        System.out.println(max);
        arrList.remove(arrList.size()-1);
        i = arrList.size()-1;
        System.out.println(arrList.size());
        System.out.println(i);
        while(arrList.isEmpty() == false) {
            System.out.println(arrList.toString());
            max = max - arrList.get(i);
            System.out.println("::::::" + max);
            arrList.remove(arrList.get(i));
            i--;
            if(max == 0) {
                check = "true";
            }
            System.out.println(Math.abs(max));
            if(arrList.contains(Math.abs(max)) || arrList.contains(max)) {
                check = "true";
            }
        }//while(arrList.isEmpty() == false);
        System.out.println(check);
    }
}