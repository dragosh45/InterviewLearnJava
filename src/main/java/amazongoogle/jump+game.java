package amazongoogle;

class Solution {
    public boolean canJump(int[] nums) {
        int maxReachable = nums[0];//init
        int i = 1;
        //not at the end and equal or can reach more then current i
        while (i < nums.length && maxReachable >= i) {
            //if current reach is bigger
            if (i + nums[i] > maxReachable) {
                //change to current reach
                maxReachable = i + nums[i];
            }
            i++;
        }
        // if reachable = to length or bigger return true
        if (maxReachable >= nums.length - 1) {
            return true;
        }
        else {
            return false;
        }
    }
}