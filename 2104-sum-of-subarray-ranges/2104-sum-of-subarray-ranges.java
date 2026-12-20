class Solution {

            //Brute force
        // long sum=0;

        // for(int i=0; i<nums.length; i++){
        //     int mx = nums[i];
        //     int mn = nums[i];
        //     for(int j=i; j<nums.length; j++){
        //         mx = Math.max(mx, nums[j]);
        //         mn = Math.min(mn, nums[j]);

        //         sum+=(mx - mn);
        //     }
        // }
        // return sum;

        /*  Monotonic Stack - Using concept of "Sum of subarray Minimums"    */
        // T.C. = O(n)  S.C = O(1)

    //Next smaller to left(index), -1 if none
    private int[] getNSL(int[] arr, int n){
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i])
                st.pop();  // strictly greater gets popped
            
            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return result;
    }

    //Next smaller to right(index), n if none
    private int[] getNSR(int[] arr, int n){
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
                st.pop();  // non - strictly greater gets popped
            
            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return result;
    }

    //Next greater to left(index), -1 if none
    private int[] getNGL(int[] arr, int n){
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()]<arr[i])
                st.pop(); // strictly smaller gets popped
            
            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return result;
    }

    //Next greater to right(index) , n if none
    private int[] getNGR(int[] arr, int n){
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i = n-1; i >=0; i--){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i])
                st.pop(); // non-strictly smaller gets popped
            
            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return result;
    }


    //sum of subarray minimums
    private long sumSubarrayMins(int[] arr, int n){
        int[] NSL = getNSL(arr, n);
        int[] NSR = getNSR(arr, n);

        long sum=0;

        for(int i=0; i<n; i++){
            long left = i - NSL[i];
            long right = NSR[i] - i;

            sum += (long)arr[i] * left * right;
        }
        return sum;
    }

    //sum of all subarray maximums
    private long sumSubarrayMaxs(int[] arr, int n){
        int[] NGL = getNGL(arr, n);
        int[] NGR = getNGR(arr, n);

        long sum = 0;

        for(int i =0; i<n; i++){
            long left = i - NGL[i];
            long right = NGR[i] - i;

            sum += (long)arr[i]*left * right;
        }
        return sum;
    }



    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        //sum(max - min) = sum(max) - sum(min)
        return sumSubarrayMaxs(nums,n) - sumSubarrayMins(nums, n);

    }
}