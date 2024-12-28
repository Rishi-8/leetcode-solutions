class Solution {
    public int trap(int[] height) {
        if(height.length == 0){
            return 0;
        }

        int start = 0;
        int end = height.length - 1;

        int leftMax = height[start], int rightMax = height[end];

        int waterTrapped = 0;

        while (start<end){
            if(leftMax<rightMax){
                start++;
                leftMax = Math.max(leftMax, height[start]);
                waterTrapped += leftMax - height[start];
            }
            else{
                end--;
                rightMax = Math.max(rightMax, height[end]);
                waterTrapped += rightMax - height[end];
            }
        }

        return waterTrapped;
    }
}