
class Solution {
    public long maxProduct(int[] nums) {

        long maxNum = 0;
        long max2 = 0;

        for(int x:nums){
            long temp = Math.abs((long)x);
            if(temp > maxNum){
                max2 = maxNum;
                maxNum = temp;
            }else if(temp > max2){
                max2 = temp;
            }
        }
        return maxNum*max2*100000;
    }
}
