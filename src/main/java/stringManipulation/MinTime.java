package stringManipulation;
//Reads from keyboard lines which represent time in HH:MM:SS format and prints the shortest time
//string split method, converts String to Int, reads lines from keyboard
//stringManipulation.MinTime.printMinTime();

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
public class MinTime {
    public static void printMinTime(){
        ArrayList<String> times = new ArrayList<String>();
        int i = 0;
        try (InputStreamReader in = new InputStreamReader(System.in);
             BufferedReader buffer = new BufferedReader(in)) {
            String line = "init";
            while (line!= null && i<=2) {
                line = buffer.readLine();
                times.add(line);
                i++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ArrayList<Integer> timeSeconds = new ArrayList<Integer>();
        int time = 0;
        for (int j = 0;j < times.size();j++) {
            String[] splitTime = times.get(j).split(":");
            time = Integer.parseInt(splitTime[0])*3600 + Integer.parseInt(splitTime[1])*60 + Integer.parseInt(splitTime[2]);
            timeSeconds.add(time);
        }
        int minTime = 370000;
        int indexMinTime = 0;
        for(int x = 0;x<timeSeconds.size();x++) {
            if(timeSeconds.get(x)<minTime) {
                minTime = timeSeconds.get(x);
                indexMinTime = x;
            }
        }
        String formatMinTime = times.get(indexMinTime);
        System.out.println("Min time in format HH:MM:SS is: "+ formatMinTime);
    }
}
