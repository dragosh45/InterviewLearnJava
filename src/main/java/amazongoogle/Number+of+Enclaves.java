package amazongoogle;

class Solution {
        public int numEnclaves(int[][] grid) {
            //calling dfs : on first row and then on last row
            for (int i = 0; i < grid.length; i++) {
                dfsCore(i, 0, grid); 
                dfsCore(i, grid[0].length - 1, grid); 
            }
            //calling dfs : on first column then on last column
            for (int j = 0; j < grid[0].length; j++) {
                dfsCore(0, j, grid); 
                dfsCore(grid.length - 1, j, grid); 
            }
            //counting remaining 1's that are not on the margins
            int count = 0;
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[0].length; j++) {
                    if (grid[i][j] == 1) {
                        count++;
                    }
                }
            }
            //returning answer
            return count;
        }
        //dfs recursive to check neighbours; adding 0 to margins and their neighbours
        public void dfsCore(int row, int col, int[][] grid) {
               if (row >= 0 && row < grid.length && col >= 0 && col < grid[0].length && grid[row][col] == 1) {
                grid[row][col] = 0; 
                dfsCore(row - 1, col, grid); 
                dfsCore(row + 1, col, grid); 
                dfsCore(row, col - 1, grid); 
                dfsCore(row, col + 1, grid); 
            }
        }
    }
/*

What    Why It's Needed
Looping over borders    To initiate DFS from every land cell connected to the edge
Recursive dfsCore() To spread the clearing to all connected 1s from each starting point
So the loops + DFS together clear out all border-connected land, and what's left are truly enclaves.
*/