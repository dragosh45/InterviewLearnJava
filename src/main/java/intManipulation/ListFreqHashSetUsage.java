package intManipulation;//Print the numbers that appear more then given number k in an array (incomplete: have to make hashet of max number and ?)
//uses HashSet, make use of index solution to count number appeareance
//intManipulation.ListFreqHashSetUsage.printList();

import java.util.*;
public class ListFreqHashSetUsage {
    //return an array with the frequency of digits
    public int[] findFreq(int givenArray[], int k) {
        int[] arrayResult = new int[givenArray.length+1];
        Arrays.fill(arrayResult,0);
        HashSet<Integer> set = new HashSet<Integer>();
        int indexGivenArray=0, indexResultArray=0;
        for(indexGivenArray=0; indexGivenArray<givenArray.length; indexGivenArray++) {
            while(indexResultArray < arrayResult.length ) {
                if( indexResultArray == givenArray[indexGivenArray] && arrayResult[indexResultArray] < k && set.contains(givenArray[indexGivenArray]) == false) {
                    arrayResult[givenArray[indexGivenArray]]++;
                }
                if(arrayResult[indexResultArray] > k) {
                    set.add(givenArray[indexGivenArray]);
                }
                indexResultArray ++;
            }
            indexResultArray=0;
        }
        return arrayResult;
    }
    public List sortDescending(int resultArray[], int k) {
        HashSet<Integer> resultSet = new HashSet<Integer>();
        HashSet<Integer> printSet = new HashSet<Integer>();
        int i = 0;
        for( int x = 0; x < resultArray.length; x++) {
            resultSet.add(resultArray[x]);
        }
        while(k > 1) {
            if(resultSet.contains(k)) {
                for( i = resultArray.length - 1 ; i>0 ; i--) {
                    if(resultArray[i] == k) {
                        printSet.add(i);
                    }
                }
            } else {
                i = resultArray.length;
            }
            k--;
        }
        List list = new ArrayList(printSet);
        Collections.reverse(list);
        return list;
    }
    public static void printList() {
        int givenArray[] = {6, 5, 2, 6, 6, 2, 1, 7, 3, 3, 3, 7, 3, 6,1};
        int k = 2;
        ListFreqHashSetUsage instance = new ListFreqHashSetUsage();

        int[] resultArray = instance.findFreq(givenArray,k);
        for (int i=0; i<resultArray.length;i++) {
            System.out.println(i + " " + resultArray[i]);
        }
        List printList = instance.sortDescending(resultArray,k);

        System.out.println(printList);
    }
}
