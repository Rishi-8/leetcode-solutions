//My Attempt
//two pointer
class Solution{
    public int[] twoSum(int[] numbers, int target){
        int start = 0;
        int last = numbers.length - 1;

        //{2,3,5,7,8,9}; target=8; result = {3,5} 
        while(start<=last){
            int sum = numbers[start] + numbers[last];
            if(sum==target) return new int[] {start+1, last+1};
            if(sum>target) last--;
            if(sum<target) start++;
        }
        return new int[] {};
    }
}