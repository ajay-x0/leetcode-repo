class Solution {
    public int[][] validArrangement(int[][] pairs) {
        //step 1 : build adjacnecy list - graph

        Map<Integer, List<Integer>> adj = new HashMap<>();

        //indegree and outdegree
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        //build the graph and calculate indegree and outdegree
        for(int[] edge : pairs){
            int u = edge[0];
            int v = edge[1];

            adj.computeIfAbsent(u,k -> new ArrayList<>()).add(v);
            outdegree.put(u, outdegree.getOrDefault(u,0) + 1);
            indegree.put(v, indegree.getOrDefault(v,0) + 1);
        }

        //step 2 : find the start node of the Euler path
        int startNode = pairs[0][0];
        for(int node : adj.keySet()){
            if(outdegree.getOrDefault(node, 0) - indegree.getOrDefault(node, 0) == 1){
                startNode = node;
                break;
            }
        }

        //step 3 : perform DFS to find the Euler path
        List<Integer> eulerPath = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(startNode);

        while(!stack.isEmpty()){
            int curr = stack.peek();
            if(adj.containsKey(curr) && !adj.get(curr).isEmpty()){
                int neighbor = adj.get(curr).remove(adj.get(curr).size() -1);
                stack.push(neighbor);
            } else{
                eulerPath.add(curr);
                stack.pop();
            }
        }

        //Step 4 : Build the result from the Euler path
        Collections.reverse(eulerPath);
        int [][] result = new int[eulerPath.size() - 1][2];
        for(int i = 0; i < eulerPath.size() -1; i++){
            result[i][0] = eulerPath.get(i);
            result[i][1] = eulerPath.get(i+1);
        }

        return result;
    }
}