
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1;
        int l = 0;
        int prev = 0;

        while (l < n) {
            int r = l;

            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                
                r++;
            }
            int length = r - l + 1;

            // Case 1: Extend current segment
            ans = Math.max(ans, Math.min(n, length + 1));

            // Case 2: Merge previous and current segments
            if (prev > 0) {
                boolean op1 = (prev == 1 || nums[l - 2] <= nums[l]);
                boolean op2 = (length == 1 || nums[l - 1] <= nums[l + 1]);
                if (op1 || op2) {
                    ans = Math.max(ans, prev + length);
                }
            }

            prev = length;
            l = r + 1;
        }

        return ans;
    }
}
