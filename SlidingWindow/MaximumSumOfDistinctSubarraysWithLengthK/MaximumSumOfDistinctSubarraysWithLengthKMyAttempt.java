//brute O(n2)

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long maxSum = 0;

        for(int i=0; i<nums.length; i++ ){
            Set<Integer> set = new HashSet<>();
            long sum = 0;
            if(i>nums.length - k){
                    break;
            }

            for(int j=i; j<=i+(k-1); j++){
                if(set.contains(nums[j])){
                    sum = 0;
                    j=(i+k) - 1;
                    continue;
                }
                set.add(nums[j]);
                sum += nums[j];
            }

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }
}