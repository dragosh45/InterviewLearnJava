package stringManipulation;
// Prints difference between 2 times , example : "1:23am-1:08am"   or   "2:23pm-1:08am"
// uses .charAt and .split
//stringManipulation.CountTimeDiff.getTimeDifference();

public class CountTimeDiff {
    public static void getTimeDifference() {
        String string = "1:23am-1:08am";
        String string2 = "2:23pm-1:08am";
        string = string2;
        String[] stringSplit = string.split("-");
        String leftString = stringSplit[0], rightString = stringSplit[1];
        System.out.println(leftString + " " + rightString);
        String[] leftSplit = leftString.split(":");
        String leftH = leftSplit[0], leftM = leftSplit[1].substring(0,2);
        int totalLeftMinutes=0;
        System.out.println(leftM);
        //if (leftM.charAt(1) == '0') {
        //totalLeftMinutes = Integer.parseInt(leftH)*60 + Integer.parseInt(leftM)*10;
        //} else {
        totalLeftMinutes = Integer.parseInt(leftH)*60 + Integer.parseInt(leftM);
        //}
        System.out.println(totalLeftMinutes);
        if(leftString.charAt(5) == 'p' || leftString.charAt(4) == 'p') {
            totalLeftMinutes = totalLeftMinutes + 720;
        }
        String[] rightSplit = rightString.split(":");
        String rightH = rightSplit[0], rightM = rightSplit[1].substring(0,2);
        int totalRightMinutes=0;
        totalRightMinutes = Integer.parseInt(rightH)*60 + Integer.parseInt(rightM);
        System.out.println(totalRightMinutes);
        if(rightString.charAt(5) == 'p' || rightString.charAt(4) == 'p') {
            totalRightMinutes = totalRightMinutes + 720;
        }
        System.out.println(totalRightMinutes + " " + totalLeftMinutes);
        int dif = 0;
        if(totalLeftMinutes > totalRightMinutes) {
            dif = totalLeftMinutes - totalRightMinutes;
        }
        else {
            dif = totalRightMinutes - totalLeftMinutes;
        }
        System.out.println("Difference is " + dif);
    }
}
