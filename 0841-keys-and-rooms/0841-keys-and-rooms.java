class Solution {
    public void dfs(int start,List<List<Integer>> rooms,boolean[] visited){
        visited[start] = true;
        for(int n : rooms.get(start)){
            if(!visited[n]) dfs(n,rooms,visited);
        }
        
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        
        boolean visited[] = new boolean[rooms.size()];
        dfs(0,rooms,visited);
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i])
                return false;
        }
        return true;
    }

    // public boolean canVisitAllRooms(List<List<Integer>> rooms) {
    //     Stack<Integer> stack = new Stack<>();
    //     boolean visited[] = new boolean[rooms.size()];
    //     stack.push(0);
    //     while(!stack.isEmpty()){
    //         int node = stack.pop();
    //         if(visited[node]) continue;
    //         visited[node] = true;
    //         for(int n : rooms.get(node)){
    //             if(!visited[n]) stack.push(n);
    //         }
    //     }
    //     for(int i = 0;i<visited.length;i++){
    //         if(!visited[i]) return false;
    //     }
    //     return true;
    // }
}