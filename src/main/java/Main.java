import intreviewProblems.Solution;
import queue.TestQueueList;
import sortOrsearch.InsertionSort;
import sortOrsearch.SelectionSort;

import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter category: ");
        int category = scan.nextInt();
        int selectedCategory = -1;
        System.out.println("Enter program: ");
        int program = scan.nextInt();
        /// 0=interview question
        /// 1=stringManipulation, 2=intManipulation, 3=sortOrsearch, 4=queue, 5=GUIexamples
        switch (category) {
            case 0:
                selectedCategory = 0;
                break;
            case 1:
                selectedCategory = 1;
                break;
            case 2:
                selectedCategory = 2;
                break;
            case 3:
                selectedCategory = 3;
                break;
            case 4:
                selectedCategory = 4;
                break;
            case 5:
                selectedCategory = 5;
                break;
            default:
                selectedCategory = -1;
                break;
        }

        if (selectedCategory == 0) {
            switch (program) {
                case 1:
                    program = 1;
                    Solution.fizzBuzz();
                    break;
            }
        }
        /// 1=AddNumber, 2=AlphaOrder, 3=Book, 4=CountTimeDiff, 5=CountVowel, 6=DashInsert, 7=HierarchyStringUsage
        /// 8=Kelements , 9=Max3 , 10=MinTime , 11=Palindrom , 12=PalindromStar , 13=Plus, 14=RepeteadLetters
        /// 15=WindowSubstring
        if (selectedCategory == 1) {
            switch (program) {
                case 1:
                    program = 1;
                    stringManipulation.AddNumber.addNumber();
                    break;
                case 2:
                    program = 2;
                    stringManipulation.AlphaOrder.alphaOrder();
                    break;
                case 3:
                    program = 3;
                    stringManipulation.Book.printMax();
                    break;
                case 4:
                    program = 4;
                    stringManipulation.CountTimeDiff.getTimeDifference();
                    break;
                case 5:
                    program = 5;
                    stringManipulation.CountVowel.countVowel();
                    break;
                case 6:
                    program = 6;
                    System.out.println(stringManipulation.DashInsert.dashInsert("199437368712216"));
                    break;
                case 7:
                    program = 7;
                    stringManipulation.HierarchyStringUsage.printHierarchy();
                    break;
                case 8:
                    program = 8;
                    System.out.println(stringManipulation.Kelements.KUniqueCharacters("2aabbacbaa"));
                    break;
                case 9:
                    program = 9;
                    stringManipulation.Max3.printMax3();
                    break;
                case 10:
                    program = 10;
                    stringManipulation.MinTime.printMinTime();
                    break;
                case 11:
                    program = 11;
                    stringManipulation.Palindrom.doPalindrom();
                    break;
                case 12:
                    program = 12;
                    System.out.println(stringManipulation.PalindromStar.checkPalindrom());
                    break;
                case 13:
                    program = 13;
                    stringManipulation.Plus.checkPlus();
                    break;
                case 14:
                    program = 14;
                    stringManipulation.RepetedLetters.repetedLetters();
                    break;
                case 15:
                    program = 15;
                    stringManipulation.WindowSubstring.showShortest();
                    break;
            }
        }
        /// 1=ArrayAddition, 2=Factorial, 3=IntIntersection, 4=ListFreqHashSetUsage, 5=SecondGreatLow,
        /// 6=Show68, 7=SumEquilibrium
        if (selectedCategory == 2) {
            switch (program) {
                case 1:
                    program = 1;
                    intManipulation.ArrayAddition.arrayAddition();
                    break;
                case 2:
                    program = 2;
                    System.out.println(intManipulation.Factorial.calculateFactorial(12));
                    break;
                case 3:
                    program = 3;
                    System.out.println(intManipulation.IntIntersection.commonElement());
                    break;
                case 4:
                    program = 4;
                    stringManipulation.CountTimeDiff.getTimeDifference();
                    intManipulation.ListFreqHashSetUsage.printList();
                    break;
                case 5:
                    program = 5;
                    System.out.println(intManipulation.SecondGreatLow.secondGreatLow(new int[]{73,4,1, 2, 3}));
                    break;
                case 6:
                    program = 6;
                    intManipulation.Show68.showResult();
                    break;
                case 7:
                    program = 7;
                    System.out.println(intManipulation.SumEquilibrium.checkEq());
                    break;
            }
        }
        /// 1=BinarySearch, 2=InsertionSort, 3=SelectionSort
        if (selectedCategory == 3) {
            switch (program) {
                case 1:
                    program = 1;
                    System.out.println(sortOrsearch.BinarySearch.binarySearch(new int[]{100,299,20022,3,0,1,22},3));
                    break;
                case 2:
                    program = 2;
                    System.out.println(Arrays.toString(InsertionSort.insertionSort(new int[]{100, 299, 20022, 3, 0, 1, 22})));
                    break;
                case 3:
                    program = 3;
                    System.out.println(Arrays.toString(SelectionSort.selectionSort(new int[]{100, 299, 20022, 3, 0, 1, 22})));
                    break;
            }
        }

        if (selectedCategory == 4) {
            switch (program) {
                case 1:
                    program = 1;
                    TestQueueList.testQueue();
                    System.out.println("?");
                    break;
            }
        }

        // Print numbers from a given keyboard range that contain 6 or 8 digits but not 6 and 8
        //intManipulation.Show68.showResult();


        //Print the numbers that appear more then given number k in an array (incomplete: have to make hashet of max number and ?)
        //uses HashSet, make use of index solution to count number appeareance
        //intManipulation.ListFreqHashSetUsage.printList();


        //Makes use of string methods (incomplete, not running)
        //stringManipulation.HierarchyStringUsage.printHierarchy();


        //Reads from keyboard lines which represent time in HH:MM:SS format and prints the shortest time
        //string split method, converts String to Int, reads lines from keyboard
        //stringManipulation.MinTime.printMinTime();

        // Prints the most 3 used words from a text -> can be made more efficient
        // Reads from text file and fills a hashmap with words / iterates over hashmap / has method to get key by value
        //stringManipulation.Book.printMax();

        // Prints the shortest windows substring , ex from string prepbytes and  pyte prints pbyte
        //TODO -> look onto
        //stringManipulation.WindowSubstring.showShortest();

        // Basic jdbc database setup, part of team project - first one (cannot find full project path anymore)
        //jdbc example: connect to local jdbc database --->   create table / insert values / execute query
        //databaseManipulation.DatabaseSetup db = new databaseManipulation.DatabaseSetup();
        //db.createTable("table description query");
        //db.execQuery("query to execute");

        // GUIexamples.GUI for XL files manipulation, part of PontajExcel project : C:\run.me.ubuntu\PontajExcel
        // example of Swing GUIexamples.GUI creation with button and frame, also this calls class GUIexamples.XLDocumentManipulation which does the excel file manipulation
        /*
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                GUIexamples.GUI.createAndShowFrame();
            }
        });
        */

        // Check if the number in stringManipulation.Palindrom
        //uses substring method to delete space, does lefthalf and righthalf and compares the 2 substrings
        //stringManipulation.Palindrom.doPalindrom();

        // Prints difference between 2 times , example : "1:23am-1:08am"   or   "2:23pm-1:08am"
        // uses .charAt and .split
        //stringManipulation.CountTimeDiff.getTimeDifference();

        // Calculates factorial recursive
        //System.out.println(intManipulation.Factorial.calculateFactorial(12));

        // Calculates length of 3 strings and puts them in order of length
        //TODO : fix not working
        // stringManipulation.Max3.printMax3();

        //converts string into asci -each char then makes selection sort - > so puts in alphabetic order
        //stringManipulation.AlphaOrder.alphaOrder();

        //converts string to char array and asks if character is digit then appends it to a string which will be used
        //in an else which will be in a next iteration where character is not digit to make a sum
        //stringManipulation.AddNumber.addNumber();

        //returns true if there are only letters in a string that have + before and after
        //"+d+=3=+s+"  => 2 letters that have + before and after
        //stringManipulation.Plus.checkPlus();

        //checks for specific number of letters to be in the string . ex: 2aabbacbaa 2 distinct letters must be in the string
        // meaning a and b in aabba
        //or : return a list with substrings that have only k elements   from a string
        //System.out.println(stringManipulation.Kelements.KUniqueCharacters("2aabbacbaa"));

        //prints second lowest and greatest number from an array, uses hashset , iterator, hasnext
        //System.out.println(intManipulation.SecondGreatLow.intManipulation.SecondGreatLow(new int[]{73,4,1, 2, 3}));

        //check if numbers in an array give 0 by subtracting from the last index index-1
        //intManipulation.ArrayAddition.arrayAddition();


        //prints the most word that has the most repetead letters
        // uses HashMap, iteration over hashmap , .Entry, .next() , pair  , string.split,
        //stringManipulation.RepetedLetters.repetedLetters();

        //insert dash between odd numbers
        //System.out.println(stringManipulation.DashInsert.dashInsert("199437368712216"));

        //count vowel
        //stringManipulation.CountVowel.countVowel();

        //prints common int elements from 2 int[] arrays, it also has a second method for sorted arrays
        //System.out.println(intManipulation.IntIntersection.commonElement());

        //Consider an array A with n of positive integers. An integer idx is called a POE (point of equilibrium) of
        // A, if A[0] + A[1] + … + A[idx – 1] is equal to A[idx + 1] + A[idx + 2] + … + A[n – 1].
        //System.out.println(intManipulation.SumEquilibrium.checkEq());

        //checks if is palindrom from a string with stars *** : a*x******b**ba*
        //System.out.println(stringManipulation.PalindromStar.checkPalindrom());
    }
}
