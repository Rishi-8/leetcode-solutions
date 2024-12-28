// my try O(n2)
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] sol = new int[n];

        for(int i=0; i<nums.length; i++){
            int base = 1;
            for(int j=0; j<nums.length; j++){
                if(i == j) continue;
                base*=nums[j];
            }
            sol[i] = base;
        }
        return sol;
    }
}
