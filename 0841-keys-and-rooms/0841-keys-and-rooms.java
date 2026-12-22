class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Stack<Integer> stack = new Stack<>();
        boolean visited[] = new boolean[rooms.size()];
        stack.push(0);
        while(!stack.isEmpty()){
            int node = stack.pop();
            if(visited[node]) continue;
            visited[node] = true;
            for(int n : rooms.get(node)){
                if(!visited[n]) stack.push(n);
            }
        }
        for(int i = 0;i<visited.length;i++){
            if(!visited[i]) return false;
        }
        return true;
    }
}