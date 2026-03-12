package intManipulation;
//Consider an array A with n of positive integers. An integer idx is called a POE (point of equilibrium) of
// A, if A[0] + A[1] + … + A[idx – 1] is equal to A[idx + 1] + A[idx + 2] + … + A[n – 1].
//System.out.println(intManipulation.SumEquilibrium.checkEq());

import java.util.Stack;




public class SumEquilibrium {
    public static int checkEq() {
        int[] array = new int[]{1, 8, 3, 7, 10, 2};
        int sumLeft = array[0];
        int sumRight = 0;
        int i = 2;
        while(i<array.length) {
            sumRight = sumRight + array[i];
            i++;
        }

        for(i=2;i<array.length;i++){
            System.out.println("L : " + sumLeft);
            System.out.println("R : " + sumRight);

            if(sumLeft - sumRight == 0){
                return i-1;
            }
            sumLeft = sumLeft + array[i-1];
            sumRight = sumRight - array[i];
        }
        return sumLeft;
    }
}
