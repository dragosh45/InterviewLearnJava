package stringManipulation;//insert dash between odd numbers
//System.out.println(stringManipulation.DashInsert.dashInsert("199437368712216"));

public class DashInsert {
    public static String dashInsert(String str) {
        char[] charArr = str.toCharArray();
        StringBuffer buffer = new StringBuffer();
        int length = charArr.length;
        for (int i=0;	i<=length-1 ;i++ ) {
            buffer.append(charArr[i]);
            if(i == length -1) {
                break;
            }
            if(Character.getNumericValue(charArr[i])%2 == 1 && Character.getNumericValue(charArr[i+1])%2 ==1 ) {
                buffer.append('-');
            }
        }
        return buffer.toString();
    }
}