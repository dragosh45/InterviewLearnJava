//prints common int elements from 2 int[] arrays, it also has a second method for sorted arrays
//System.out.println(intManipulation.IntIntersection.commonElement());
package intManipulation;

import java.util.*;
public class IntIntersection {
    public static String commonElement(){
        int[] arrayB = new int[]{3, 7, 8, 9, 10, 11, 4, 2,500, 5, 6};
        int[] arrayA = new int[]{700,4, 2, 5,100,99, 6};
        HashSet<Integer> set = new HashSet<Integer>();
        ArrayList<Integer> intersection = new ArrayList<>();
        for(int i=0; i<arrayA.length; i++) {
            set.add(arrayA[i]);
        }
        for(int i=0; i<arrayB.length; i++) {
            if(set.contains(arrayB[i]) == true) {
                intersection.add(arrayB[i]);
            }
        }
        return intersection.toString();
    }
    public static boolean commonElement2() {
        //arrays must be sorted
        int[] arrayB = new int[]{};
        int[] arrayA = new int[]{};
        int sizeA = arrayA.length;
        int sizeB = arrayB.length;
        int size;
        int j = 0;
        int i = 0;
        while((i<sizeA) && (j<sizeB)) {
            if(arrayA[i] == arrayB[j]) {
                return true;
            }
            else if(arrayA[i]<arrayB[j]) {
                i++;
            }
            else {
                j++;
            }
        }
        return false;
    }
}