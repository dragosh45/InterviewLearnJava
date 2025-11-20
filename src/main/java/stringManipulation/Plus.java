package stringManipulation;
//returns true if there are only letters in a string that have + before and after
//"+d+=3=+s+"  => 2 letters that have + before and after
//stringManipulation.Plus.checkPlus();

public class Plus {
    public static boolean checkPlus() {
        String string = "+d+=3=+s+";
        int i = 1, j = 0, ct = 0, cf = 0, cc = 0;
        char c = 'c', cs = 'c', cd = 'd';
        while (j < string.length()) {
            if (Character.isLetter(string.charAt(j)) == true) {
                cc++;
            }
            j++;
        }
        while (i < string.length() - 1) {
            cs = string.charAt(i - 1);
            System.out.println("S: " + cs);
            c = string.charAt(i);
            System.out.println("C: " + c);
            cd = string.charAt(i + 1);
            System.out.println("D: " + cd);
            if ((Character.isLetter(c) == true) && (cs == '+') && (cd == '+')) {
                ct++;
            } else {
                cf++;
            }
            i++;
        }
        System.out.println("TRUE COUNTS: " + ct + " FALSE COUNTS: " + cf);
        System.out.println("LEtters " + cc + " TRUE COUNTS : " + ct);
        if (cc == ct) {
            return true;
        }
        return false;
    }
}