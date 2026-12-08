class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long diff=0;

        if(Arrays.equals(nums, new int[] {0})){
            return 0;
        }

        long minDiff = Long.MAX_VALUE;
        int result=0;

        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        for(int i=0; i<n; i++){
            long leftAvg = prefix[i] / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (prefix[n - 1] - prefix[i]) / (n - i - 1);
            }

            diff = Math.abs(leftAvg - rightAvg);

            if(minDiff>diff){
                minDiff = diff;
                result = i;
            }
            
        }
        return result;
        
        
    }
}