class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Collections.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0; i<nums.length-3; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;

            int start = i+1;
            int end = nums.length-1;
            while(start!=end){
                int sum = nums[i] + nums[start] + nums[end];
                if(sum==target) list.add(Arrays.asList(nums[i], nums[start], nums[end]));
                if(sum<target) start++;
                if(sum>target) end--;
            }
        }
        return list;
    }
}