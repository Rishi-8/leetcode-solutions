class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> stack = new Stack<>();  //index, height
        int maxArea = 0;

        for(int i=0; i<heights.length; i++){
            int curHeight = heights[i];
            int index = i;
            while(!stack.isEmpty() && stack.peek()[1]>curHeight){
                int[] pair = stack.pop();
                int area = pair[1] * i-pair[0];        //popped height * current index - index of popped height
                maxArea = Math.max(maxArea, area);
                index = pair[0];               //give index of the popped height
            }
            stack.push(new int[] {index, curHeight});
        }

        while(!stack.isEmpty()){
            int[] pair = stack.pop();
            int area = pair[1] * ((heights.length-1) * (pair[0] - 1));
            maxArea = Math.max(area, maxArea);
        }

        return maxArea;
    }class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> stack = new Stack<>();  //index, height
        int maxArea = 0;

        for(int i=0; i<heights.length; i++){
            int curHeight = heights[i];
            int index = i;
            while(!stack.isEmpty() && stack.peek()[1]>curHeight){
                int[] pair = stack.pop();
                int area = pair[1] * (i-pair[0]);        //popped height * current index - index of popped height
                maxArea = Math.max(maxArea, area);
                index = pair[0];               //give index of the popped height
            }
            stack.push(new int[] {index, curHeight});
        }

        for (int[] pair : stack) {
            int index = pair[0];
            int height = pair[1];
            maxArea = Math.max(maxArea, height * (heights.length - index));
        }

        return maxArea;
    }
}
}