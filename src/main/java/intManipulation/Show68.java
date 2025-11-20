package intManipulation;
// Print numbers from a given keyboard range that contain 6 or 8 digits but not 6 and 8
//intManipulation.Show68.showResult();

import java.util.Scanner;
import java.util.ArrayList;
public class Show68 {
    public static void showResult(){
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter L: ");
        int l = keyboard.nextInt();
        System.out.println("Enter H");
        int h = keyboard.nextInt();

        System.out.println("l is: " + l + " h is: " + h);

        ArrayList<Integer> numbers = new ArrayList<Integer>();
        int count = l;
        int countCopy = 0;
        int digit = 0;
        int i = 0;
        int j = 0;
        while (count<=h) {
            countCopy = count;
            while(countCopy != 0) {
                digit = countCopy%10;
                if(digit == 6 ) {
                    i++;
                }
                if(digit == 8 ) {
                    j++;
                }
                countCopy = countCopy/10;
            }
            if(i!=0 && j==0) {
                numbers.add(count);
            }
            if(i==0 && j!=0) {
                numbers.add(count);
            }
            i = 0;
            j = 0;
            count++;
        }
        System.out.println(numbers.toString());
    }
}
