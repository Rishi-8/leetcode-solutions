// My Attempt Bruteforce O(n square)

class Solution {
    public int findMin(int[] nums) {
        int numsSize = nums.length;
        int smallest = nums[1];

        for(int i=0; i < numsSize - 1; i++){
            for(int j=0; j < numsSize; j++){
                if(nums[j] < nums[i]){
                    smallest = Math.min(smallest, nums[j]);
                }
            }
        }

        return smallest;
    }
}

// My Better Attempt O(n)

class Solution {
    public int findMin(int[] nums) {
        int smallest = nums[0];
        for(int i=1; i<nums.length; i++){
            if(nums[i] < nums[i-1]){
                smallest = nums[i];
                return smallest;
            }
        }
        return smallest;
    }
}