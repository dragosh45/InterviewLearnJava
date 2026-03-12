package amazongoogle;

class Solution {
    public int longestConsecutive(int[] nums) {
        //using a hashset because check fast if number present in array
        Set<Integer> set = new HashSet<>();
        for(int num: nums) {
            set.add(num);
        }
        
        int ans = 0;
        //iterate over numbers and check using set if it contains number - 1
        for(int num: nums) {
            if (!set.contains(num - 1)) {
                //saving number to start a sequence from it since didnt find a predecesor
                int currentNum = num;
                int currentStreak = 1;
                //if +1 number exists we can extend the sequence
                while (set.contains(currentNum + 1)) {
                    currentStreak++;
                    currentNum++;
                }
                //if bugger sequence found save it
                if (currentStreak > ans) {
                    ans = currentStreak;
                }
            }
        }
        
        return ans;
    }
}
