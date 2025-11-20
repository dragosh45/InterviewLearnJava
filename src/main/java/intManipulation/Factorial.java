// Calculates factorial recursive
//System.out.println(intManipulation.Factorial.calculateFactorial(12));

package intManipulation;

public class Factorial {
    public static int calculateFactorial(int n) {
        if(n==1) {
            return 1;
        } else {
            return calculateFactorial(n-1)*(n);
        }
    }
}