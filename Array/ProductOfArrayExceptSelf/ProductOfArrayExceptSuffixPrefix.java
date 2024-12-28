//prefix suffix product approach

//nums = [2,1,4,5]

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suff = new int[n];

        pre[0] = 1;
        for(int i=1; i<n; i++){
            pre[i] = pre[i-1] * nums[i-1];
        }        
        //pre = [1,2,2,8]

        suff[n-1] = 1;
        for(int i=n-2; i>=0; i--){
            suff[i] = suff[i+1] * nums[i+1];
        }
        //suff = [20, 20, 5, 1]

        int[] soln = new int[n];
        for(int i=0; i<n; i++){
            soln[i] = suff[i] * pre[i];
        }
        //soln = [40, 40, 10, 8]

        return soln;
    }
}