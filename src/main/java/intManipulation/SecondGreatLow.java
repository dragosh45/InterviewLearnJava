package intManipulation;
//prints second lowest and greatest number from an array, uses hashset , iterator, hasnext
//System.out.println(intManipulation.SecondGreatLow(new int[]{73,4,1, 2, 3}));

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class SecondGreatLow {

    public static String secondGreatLow(int[] arr) {
        Arrays.sort(arr);
        int i,j=0;
        if(arr.length == 1) {
            return String.valueOf(arr[0]) + " " + String.valueOf(arr[0]);
        }
        if(arr.length == 2) {
            return String.valueOf(arr[1]) + " " + String.valueOf(arr[0]);
        }
        if(arr.length == 3) {
            return String.valueOf(arr[1]) + " " + String.valueOf(arr[1]);
        }
        HashSet<Integer> set = new HashSet<Integer>();
        for(i=0;i<arr.length;i++) {
            set.add(arr[i]);
        }
        int[] newArr = new int[set.size()];
        Iterator<Integer> it = set.iterator();
        while(it.hasNext()){
            newArr[j] = it.next();
            j++;
        }
        Arrays.sort(newArr);
        String string = String.valueOf(newArr[1]) + " " + String.valueOf(newArr[newArr.length-2]);
        return string;
    }

}