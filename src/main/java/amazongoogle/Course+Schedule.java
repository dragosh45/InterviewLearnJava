package amazongoogle;

class Solution {
    //adjency list for neighbour to what node it goes: 1 to 2, 2 to 0..
    private List<List<Integer>> adj = new ArrayList<>();
    //state of node hashmap Univsited/Visited/Proces
    private Map<Integer, String> state = new HashMap<>();
    private boolean cycleFound = false;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //for each node (course) add a empty arraylist
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
            state.put(i, "U");
        }
            //iterate over all prerequiste list
        for(int i = 0; i < prerequisites.length; i++) {
            //take prerequisite for node i
            int[] req = prerequisites[i];
            int fromNode = req[1];
            int toNode = req[0];
            //add for each node to what node it goes
            adj.get(fromNode).add(toNode);
        }
            //iterate over each course(node) and if state is Univisited do dfs to mark 
            //them as Visited or Processed
        for(int i = 0; i < numCourses; i++) {
            if (state.get(i).equals("U")) {
                dfs(i);
            }
            //dfs tels if cycle was found-> cannot take course
            if (cycleFound == true) {
                return false;
            }
        }
        return !cycleFound;
    }

    public void dfs(int node) {
        if (state.get(node).equals("U")) {
            //mark V if is U
            state.put(node, "V");
            //get nodes it visits and call recursive to mark V
            List<Integer> neighbors = adj.get(node);
            for(int nei: neighbors) {
                dfs(nei);
            }
            //after node and all neighbors visited mark Processed so its skiped 
            //in future recursive calls
            state.put(node, "P");
        }
        //if it was visited found cycle because dfs is called by +1 node (0 then 1 then 2)
        //does not need to check for P as because neighbours are called it does not complete to put P
        else if (state.get(node).equals("V")) {
            cycleFound = true;
        }
    }


}
