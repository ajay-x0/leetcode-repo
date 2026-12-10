class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        //Brute force
        // for(int [] operation : operations){
        //     for(int i=0; i<nums.length; i++){
        //         if(nums[i] == operation[0])
        //             nums[i]=operation[1];
        //     }
        // }
        // return nums;

        Map<Integer, Integer> pos = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            pos.put(nums[i],i);
        }

        for(int[] operation : operations){
            int old = operation[0];
            int N = operation[1];
            int idx = pos.get(old);
            nums[idx] = N;
            pos.remove(old);
            pos.put(N, idx);
        }
        return nums;
    }
}