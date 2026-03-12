package amazongoogle;

class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];//keping length of substrings
        dp[0] = 1;
        int ans = 1;
        //2 loops one on all array, second in loop of current i until i
        for(int i = 1; i < nums.length; i++) {
            dp[i] = 1;//init with 1 so length 1
            for(int j = 0; j < i; j++) {//check all other values to include in the substring if
                //if number found bigger then the biggest in the substring
               if (nums[j] < nums[i]) {//if found number bigger then
//"Out of all the LIS that could end before me (nums[j]),
// pick the longest one I can extend, and add myself to it."
                   dp[i] = Math.max(dp[i], dp[j] + 1);//adding new max to substring if found bigger
                   //adding 1 if found to length and
                   //and comparing 
               } 
            }
//Every time dp[i] becomes the new highest LIS length, ans gets updated.
            ans = Math.max(ans, dp[i]);
        }
        
        return ans;
    }
}