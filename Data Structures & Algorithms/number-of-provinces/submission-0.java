class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] visited = new boolean[isConnected.length];
        int province = 0;
        for(int i = 0;i<isConnected.length;i++){
            if(!visited[i]){
                dfs(isConnected,i,visited);
                province++;
            }
        }

        return province;
    }

    private void dfs(int[][] graph, int node,boolean[] visited){
        visited[node] = true;
        for(int next = 0;next<graph.length;next++){
            if(graph[node][next] ==1 && !visited[next]){
                dfs(graph,next,visited);
            }
        }
    }
}