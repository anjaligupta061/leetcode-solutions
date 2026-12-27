class Solution {
    public void dfs(int city, int[][] isConnected, int[] vis){
        vis[city] = 1;

        int n = isConnected.length;
        for(int nextCity=0;nextCity<n;nextCity++){
            if(isConnected[city][nextCity] == 1 && vis[nextCity] == 0){
                dfs(nextCity, isConnected, vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] vis = new int[n];
        int count = 0;

        // for(int i=0;i<n;i++){
        //     if(vis[i] == 1) continue;

        //     count++;

        //     vis[i] = 1;
        //     Queue<Integer> q = new LinkedList<>();
        //     q.offer(i);

        //     while(!q.isEmpty()){
        //         int city = q.poll();

        //         for(int nextCity=0;nextCity<n;nextCity++){
        //             if(isConnected[city][nextCity] == 1 && vis[nextCity] == 0){
        //                 vis[nextCity] = 1;
        //                 q.offer(nextCity);
        //             }
        //         }
        //     }
        // }
        // return count;

        for(int i=0;i<n;i++){
            if(vis[i] == 1) continue;

            count++;

            dfs(i, isConnected, vis);
        }
        return count;
    }
}