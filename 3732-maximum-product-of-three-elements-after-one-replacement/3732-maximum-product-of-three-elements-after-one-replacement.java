
class Solution {
    public long maxProduct(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        long pair1 = (long) nums[0] * nums[1];
        long pair2 = (long) nums[n-2] * nums[n-1];
        long pair3 = (long) nums[0] * nums[n-1];

        long maxPair = Math.max(
            Math.abs(pair1),
            Math.max(Math.abs(pair2), Math.abs(pair3))
        );

        return maxPair * 100000;
    }
}
