// Prints the most 3 used words from a text -> can be made more efficient
// Reads from text file and fills a hashmap with words / iterates over hashmap / has method to get key by value
//stringManipulation.Book.printMax();

package stringManipulation;

import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Book {
    public static String getKeyByValue(HashMap<String,Integer> map, Integer value) {
        for (HashMap.Entry<String,Integer> entry : map.entrySet()) {
            if (Objects.equals(value, entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }
    public static void printMax() {
        HashMap<String,Integer> book = new HashMap<String,Integer>();
        int i = 0;
        BufferedReader reader;
        try {
            reader = new BufferedReader(new FileReader("C:\\ForInterviewOrLearn\\src\\\\main\\java\\stringManipulation\\book.txt"));
            String line = reader.readLine();
            while (line != null) {
                String[] splitLine = line.split(" ");
                while( i < splitLine.length -1 ) {
                    if(book.containsKey(splitLine[i]) == false) {
                        book.put(splitLine[i], 1);
                    } else {
                        book.put(splitLine[i], book.get(splitLine[i]) + 1);
                    }
                    i++;
                }
                line = reader.readLine();
                i = 0;
            }
            reader.close();
        } catch(IOException ex) {
            System.out.println("File not found");
            ex.printStackTrace();
        }

        //Set<Integer> setInt = new HashSet<Integer>(book.keySet());

        List<Integer> listInt = new ArrayList<Integer>(book.values());
        Collections.sort(listInt);
        System.out.println(listInt.get(listInt.size()-1) + " " + getKeyByValue(book,listInt.get(listInt.size()-1)));
        System.out.println(listInt.get(listInt.size()-2) + " " + getKeyByValue(book,listInt.get(listInt.size()-2)));
        System.out.println(listInt.get(listInt.size()-3) + " " + getKeyByValue(book,listInt.get(listInt.size()-3)));


        /*
        //Print hashmap

        Iterator iter = book.entrySet().iterator();
        while (iter.hasNext()) {
            HashMap.Entry pair = (HashMap.Entry)iter.next();
                System.out.println((int) pair.getValue());
                System.out.println((String) pair.getKey());
        }
        */
        //Code before update
        /*
        int max1 = 0;
        int max2 = 0;
        int max3 = 0;
        String word1 = "nada";
        String word2 = "nada";
        String word3 = "nada";
        Iterator iter = book.entrySet().iterator();
        while (iter.hasNext()) {
            HashMap.Entry pair = (HashMap.Entry)iter.next();
            if (((int) pair.getValue()> max1)) {
                //adjToAppendList.put((Integer)pair.getKey(), (ArrayList<Vertex>) pair.getValue());
                //iter.remove();
                max1 = (int) pair.getValue();
                word1 = (String) pair.getKey();
            }
        }

        book.remove(word1);
        iter = book.entrySet().iterator();
        while (iter.hasNext()) {
            HashMap.Entry pair = (HashMap.Entry)iter.next();
            if (((int) pair.getValue()> max2)) {
                //adjToAppendList.put((Integer)pair.getKey(), (ArrayList<Vertex>) pair.getValue());
                //iter.remove();
                max2 = (int) pair.getValue();
                word2 = (String) pair.getKey();
            }
        }
        book.remove(word2);
        iter = book.entrySet().iterator();
        while (iter.hasNext()) {
            HashMap.Entry pair = (HashMap.Entry)iter.next();
            if (((int) pair.getValue()> max3)) {
                //adjToAppendList.put((Integer)pair.getKey(), (ArrayList<Vertex>) pair.getValue());
                //iter.remove();
                max3 = (int) pair.getValue();
                word3 = (String) pair.getKey();
            }
        }
        book.remove(word3);
        System.out.println(word1 + " " + max1);
        System.out.println(word2 + " " + max2);
        System.out.println(word3 + " " + max3);
         */
    }
}
