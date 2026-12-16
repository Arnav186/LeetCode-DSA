class Solution {
    public int numTrees(int n) {
        int[] newtree = new int[n+1];
        
        for(int i = 0; i <= n; i++){
            newtree[i] = 1;
        }

        for(int nodes = 2; nodes <= n; nodes++){
            int total = 0;

            for(int root = 1; root <= nodes; root++){
                total += newtree[root-1] * newtree[nodes-root];
            }
            newtree[nodes]= total;
        }
        return newtree[n];
    }
}
