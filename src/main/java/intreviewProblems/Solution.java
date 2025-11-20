package intreviewProblems;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class Solution {
    /*
Given a number 𝑛 n, for each integer 𝑖 i in the range from 1 to 𝑛 n inclusive, print one value per line as follows:
If 𝑖 i is a multiple of both 3 and 5, print "FizzBuzz".
If 𝑖 i is a multiple of 3 (but not 5), print "Fizz".
If 𝑖 i is a multiple of 5 (but not 3), print "Buzz".
If 𝑖 i is not a multiple of 3 or 5, print the value of 𝑖i.
     */
    public static void fizzBuzz() throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter input n integer: ");
        int n = Integer.parseInt(bufferedReader.readLine().trim());

        // Write your code here
        for(int i=1; i <= n; i++) {
            if(i%3==0 && i%5==0) {
                System.out.println("FizzBuzz");
            } else if(i%3==0) {
                System.out.println("Fizz");
            } else if(i%5==0) {
                System.out.println("Buzz");
            } else{
                System.out.println(i);
            }
        }

        bufferedReader.close();
    }

}
