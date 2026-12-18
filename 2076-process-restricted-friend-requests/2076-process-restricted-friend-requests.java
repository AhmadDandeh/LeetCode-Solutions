class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU friends = new DSU(n);
        
        boolean[] ans = new boolean[requests.length];
        Outer: for(int i =0; i< requests.length; i++){
            int f1 = friends.find(requests[i][0]);
            int f2 = friends.find(requests[i][1]);
            if(f1 == f2){ans[i]= true; continue;}
            
            for(int[] r: restrictions){
                int x = friends.find(r[0]);
                int y = friends.find(r[1]);
                if((x == f1 && y == f2) || (x == f2 && y == f1)) {continue Outer;}
            }
            ans[i] = true;
            friends.union(f1, f2);
        }
        return ans;
    }

    class DSU{
        int[] parent;

        DSU(int n){
            parent = new int[n];
            for(int i =0; i<n; i++) parent[i] = i;
        }

        public int find(int j){
            if(parent[j] != j) parent[j] = find(parent[j]);
            return parent[j];
        }

        public void union(int i, int j){
            int iP = find(i);
            int jP = find(j);
            if(iP == jP) return;
            else if(iP < jP) parent[jP] = iP;
            else parent[iP] = jP;
        }
    }
}