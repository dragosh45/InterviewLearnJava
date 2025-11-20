//converts string into asci -each char then makes selection sort - > so puts in alphabetic order
//stringManipulation.AlphaOrder.alphaOrder();

package stringManipulation;

public class AlphaOrder {
    public static void alphaOrder() {
        String string = "abstracti",newString = "";
        char c = 'c';
        int smallest,j,i,asciiC,m=0,aux;
        int[] asciiArray = new int[string.length()];
        for (int k=0;k<string.length() ;k++ ) {
            c = string.charAt(k);
            asciiC = (int) c;
            asciiArray[m] = asciiC;
            m++;
        }
        for(i=0;i<asciiArray.length;i++) {
            smallest = i;
            for(j=i+1;j<asciiArray.length;j++) {
                if(asciiArray[smallest]>=asciiArray[j]) {
                    smallest = j;
                }
            }
            if(smallest !=i) {
                aux = asciiArray[i];
                asciiArray[i] = asciiArray[smallest];
                asciiArray[smallest] = aux;
            }
        }
        for(int l =0;l<asciiArray.length;l++) {
            newString = newString + (char)asciiArray[l];
        }
        System.out.println(newString);
    }
}
