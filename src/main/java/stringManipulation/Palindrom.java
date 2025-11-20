// Check if the number in stringManipulation.Palindrom
//uses substring method to delete space, does lefthalf and righthalf and compares the 2 substrings
//stringManipulation.Palindrom.doPalindrom();
package stringManipulation;

public class Palindrom {
    public static void doPalindrom() {
        String string = "ee yy ee ", check = "false", leftHalf = "",rightHalf = "",reverse = "";
        int i,j;
        char c = 'c';
        for ( i = 0 ; i<string.length() ; i++ ) {
            c = string.charAt(i);
            if(c == ' ') {
                string = string.substring(0,i) + string.substring(i+1,string.length());
            }
        }
        System.out.println(string.length());
        if(string.length()%2 == 0) {
            leftHalf = string.substring(0,string.length()/2);
            rightHalf = string.substring(string.length()/2,string.length());
        } else {
            leftHalf = string.substring(0,string.length()/2);
            rightHalf = string.substring(string.length()/2+1,string.length());
        }

        for( i = rightHalf.length()-1; i>=0; i-- ) {
            c = rightHalf.charAt(i);
            reverse = reverse + c;
        }
        if(leftHalf.equals(reverse)) {
            check = "true";
        }
        System.out.println(leftHalf + ":" + rightHalf + ":" + reverse + ":" +check);
    }
}