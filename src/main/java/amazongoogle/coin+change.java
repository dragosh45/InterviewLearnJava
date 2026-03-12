package amazongoogle;

class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];//dynamic prog array
        return f(amount, coins, dp);//recursive f
    }
    
    int f(int i, int[] coins, int[] dp) {
        if (i <= 0) {
            return 0;//amount 0
        }
        else {
            int ans = -1;//value answer
            if (dp[i] != 0) {
                return dp[i];//if not 0 amount still left,so return am
            }//amount left return,not able to process exactly amount
            for(int coin: coins) {
                if (coin <= i) {//if coin less then amount
        //process again recursive: amount - usedcoinvalue
                    int val = f(i - coin, coins, dp);
        //if not -1 (no combination found)
                    //initial value processes or
    //Or, the new result val + 1 is better (smaller) than the current best.
                    //meaning lesser coins
                    if (val != -1 && (ans == -1 || val + 1 < ans)) {
                //used another coin so add 1
                        ans = val + 1;
                    }
                }
            }
            dp[i] = ans;
            return ans;
        }
    }
}
/*
        Suppose:

You're trying to find the minimum number of coins to make up amount = 7.

Available coins: [1, 3, 4]

In some iteration, i = 7, and coin = 3:

So val = f(7 - 3) = f(4) returns 1 (you can make 4 with just one coin).

val + 1 = 2 → using this coin leads to 2 coins total.

Then:

if (val != -1 && (ans == -1 || 2 < ans)) {
    ans = 2;
}
        */

/*
Break the problem into smaller overlapping subproblems, and use a dp[] array to memoize already computed results.

This avoids solving the same subproblem multiple times — drastically improving performance.
*/