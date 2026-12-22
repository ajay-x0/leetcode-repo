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

        return map.values()
                  .stream()
                  .sorted()
                  .limit(map.size() - k)
                  .mapToInt(Integer::intValue)
                  .sum();
    }
}