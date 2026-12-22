class Solution {
    public int minDeletion(String s, int k) {
       int result=0;

       HashMap<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        if(map.size()<= k){
            return 0;
        }

        List<Integer> freqs = new ArrayList<>(map.values());
        Collections.sort(freqs);

        int toRemove = map.size() - k;

        for(int i =0; i<toRemove; i++){
            result += freqs.get(i);
        }
        return result;
    }
}