//converts string to char array and asks if character is digit then appends it to a string which will be used
//in an else which will be in a next iteration where character is not digit to make a sum
//stringManipulation.AddNumber.addNumber();

package stringManipulation;

public class AddNumber{
    public static void addNumber() {
        String str ="7Yes9 Sir2" + 'e';
        char[] charArr = str.toCharArray();
        int length = charArr.length,i=0,currentNumber=0,sum=0;
        char c = 'c';
        StringBuilder nrBuffer = new StringBuilder();
        boolean check = false;
        while(i<length) {
            c = charArr[i];
            System.out.println(c);
            if(Character.isDigit(c)==true) {
                nrBuffer.append(c);
            }
            else {
                try{
                    currentNumber = Integer.valueOf(nrBuffer.toString());
                    //System.out.println(currentNumber);
                    sum = sum + currentNumber;
                    nrBuffer = new StringBuilder();
                }
                catch(Exception e) {

                }
            }
            i++;
        }
        System.out.println("sum " + sum);
    }
}