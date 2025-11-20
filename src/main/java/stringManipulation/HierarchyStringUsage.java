//Makes use of string methods (incomplete, not running)
//stringManipulation.HierarchyStringUsage.printHierarchy();

package stringManipulation;

public class HierarchyStringUsage {
    public static void printHierarchy() {
        String stringResult = "(“John”, (“Jasmine”, (“Jay”)), (“Johanna”))";
        String string = "(“John”, (“Jasmine”, (“Jay”), (“Unavailable”)), (“Unavailable”, (“Jack”, (“Jeremy”))), (“Johanna”))";
        String findString = "";
        String findString2 = "";
        String unaString = ", (“Unavailable”)";
        String unaString2 = ", (“Unavailable”,";
        String delimiter = "), ";
        String newString = "";
        int unaLength = unaString.length();
        int unaLength2 = unaString2.length();
        //boolean check = false;
        //char a = 'c', b = 'c';
        System.out.println(unaLength);
        System.out.println(unaLength2);
        //if(string.indexOf("(“Unavailable”)") != -1) {
        //	System.out.println(string.indexOf("(“Unavailable”"));
        //}
        for ( int i = 0 ; i<string.length() - unaLength2 ; i++ ) {
            //a = string.charAt(j);
            findString = string.substring(i,i + unaLength);
            //findString2 = string.substring(i,i + unaLength2);
            System.out.println(findString);
            if(findString.equals(unaString2)) {
                //check == true;
                System.out.println("****" + findString);
                System.out.println(string.indexOf(findString));
                System.out.println(string.indexOf(delimiter));
                newString = string.replace(string.substring(string.indexOf(findString),string.indexOf(delimiter)),"");
            }/*
			if(findString.equals(unaString)) {
				newString = string.replace(findString,"");
			}*/
        }
        System.out.println(newString);
    }
}
