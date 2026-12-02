class Solution {

    int[] parent;
    int[] rank;

    int find(int x){
        if(x == parent[x]){
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    void Union(int x, int y){
        int x_parent = find(x);
        int y_parent = find(y);

        if(x_parent == y_parent){
            return;
        }

        if(rank[x_parent] > rank[y_parent]){
            parent[y_parent] = x_parent;
        }else if(rank[x_parent] < rank[y_parent]){
            parent[x_parent] = y_parent;
        }else{
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];
        for(int i=0; i<n; i++){
            parent[i] = i;
        }

        for(List<Integer> p : pairs){
            Union(p.get(0), p.get(1));
        }
        

        Map<Integer, List<Integer>> mp = new HashMap<>();
        for(int i=0; i<n; i++){
            mp.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }

        char[] res = s.toCharArray();
        for(List<Integer> indices : mp.values()){
            char[] chars = new char[indices.size()];
            for(int k =0; k< indices.size(); k++){
                chars[k] = s.charAt(indices.get(k));
            }

            Arrays.sort(chars);

            for(int k=0; k< indices.size(); k++){
                res[indices.get(k)] = chars[k];
            }

            
        }
    

    // private void solve(String s, List<List<Integer>> pairs,
    //                    Set<String> visited) {

    //     if (visited.contains(s)) {
    //         return;
    //     }

    //     visited.add(s);


    //     if (s.compareTo(smallest) < 0) {
    //         smallest = s;
    //     }


    //     for (List<Integer> pair : pairs) {

    //         int first = pair.get(0);
    //         int second = pair.get(1);

    //         String newString = swap(s, first, second);

    //         solve(newString, pairs, visited);
    //     }
    // }

    // private String swap(String s, int i, int j) {

    //     char[] chars = s.toCharArray();

    //     char temp = chars[i];
    //     chars[i] = chars[j];
    //     chars[j] = temp;

    //     return new String(chars);
    // }

    return new String(res);
    }
}
