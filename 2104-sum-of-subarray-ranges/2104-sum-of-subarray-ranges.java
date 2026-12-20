class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;

        for(int i=0; i<nums.length; i++){
            int mx = nums[i];
            int mn = nums[i];
            for(int j=i; j<nums.length; j++){
                mx = Math.max(mx, nums[j]);
                mn = Math.min(mn, nums[j]);

                sum+=(mx - mn);
            }
        }
        return sum;
    }
}