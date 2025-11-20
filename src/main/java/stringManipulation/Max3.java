// Calculates length of 3 strings and puts them in order of length
//TODO : fix not working
// stringManipulation.Max3.printMax3();

package stringManipulation;

public class Max3 {
    public static void printMax3() {
        String[] stringArr = new String[] {"coderr","byte","code"};
        int i = 0, length = 0, max1 = 0,max2 = 0,max3 = 0;
        while(i<stringArr.length) {
            length = stringArr[i].length();
            if(length >max1) {
                max3 = max2;
                max2 = max1;
                max1 = length;
            }
            else if(length > max2){
                max3 = max2;
                max2 = length;
            }
            else if(length > max3 ) {
                max3 = length;
            }
            i++;
        }
        System.out.println(max3);
    }
}
