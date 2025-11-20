//checks if is palindrom from a string with stars *** : a*x******b**ba*
//System.out.println(stringManipulation.PalindromStar.checkPalindrom());

package stringManipulation;

public class PalindromStar {
    public static boolean checkPalindrom() {
        String string = "a*bb*****b**ba*";
        int i = 0, j = string.length()-1;
        char cl = 'c', cr = 'c';
        boolean check = true,checkLeft = true,checkRight = true;
        System.out.println(string.length());
        if(string.length()%2 == 0) {
            i = 0; j = string.length()-1;
            while(i<string.length()/2 && j>=string.length()/2 && check == true){
                cl = string.charAt(i);
                cr = string.charAt(j);
                System.out.println(cl);
                System.out.println("*" + cr);
                if(cl == '*') {
                    i++;
                } else {
                    checkLeft = false;
                }
                if(cr == '*') {
                    j--;
                } else {
                    checkRight = false;
                }
                if(checkLeft == false && checkRight == false) {
                    if(cl != cr) {
                        check = false;
                    }
                    checkLeft = true; checkRight = true;
                    i++;
                    j--;
                }

            }

        } else {
            i = 0; j = string.length()-1;
            while(i<=string.length()/2 && j>=string.length()/2 && check == true){
                cl = string.charAt(i);
                cr = string.charAt(j);
                if(cl == '*') {
                    i++;
                } else {
                    checkLeft = false;
                }
                if(cr == '*') {
                    j--;
                } else {
                    checkRight = false;
                }
                if(checkLeft == false && checkRight == false) {
                    if(cl != cr) {
                        check = false;
                    }
                    checkLeft = true; checkRight = true;
                    i++;
                    j--;
                }
            }
        }

        System.out.println(check);
        return check;
    }
}