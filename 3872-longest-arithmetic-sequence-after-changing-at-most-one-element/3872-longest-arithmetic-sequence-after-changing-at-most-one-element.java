class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int m = n - 1;

        int[] left = new int[m];
        int[] right = new int[m];

        // Consecutive equal differences ending at i
        left[0] = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Consecutive equal differences starting at i
        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 2;

        // Case 1: Modify an endpoint
        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, left[i] + 2);
        }

        ans = Math.min(ans, n);

        // Case 2: Modify an interior element
        for (int i = 0; i < m - 1; i++) {

            long sum = (long) diff[i] + diff[i + 1];

            // Common difference must be an integer
            if (sum % 2 != 0) {
                continue;
            }

            long d = sum / 2;

            int l = 0;
            int r = 0;

            // Extend to the left
            if (i > 0 && diff[i - 1] == d) {
                l = left[i - 1];
            }

            // Extend to the right
            if (i + 2 < m && diff[i + 2] == d) {
                r = right[i + 2];
            }

            // Two middle differences + left + right
            int len = l + 2 + r;

            ans = Math.max(ans, len + 1);
        }

        return ans;
    }
}