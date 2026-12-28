class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        for(int i=0; i<n; i++){
            if(lights[i]>0){
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n-1, i + lights[i]);

                diff[L] += 1;
                if(R+1 < n)
                    diff[R+1] -= 1;
            }
        }

        int Sum=0;
        int result=0;

        for(int i=0; i<n; i++){
            Sum += diff[i];

            if(Sum == 0){
                result++;

                Sum += 1;
                int R = Math.min(n-1, i+2);

                if(R+1 < n){
                    diff[R+1] -= 1;
                }
            }
        }
        return result;
    }
}