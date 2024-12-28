// using monotonic stack in decreasing order
//[9,8,5,4,2,1] decreasing order
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<int[]> stack = new Stack<>(); //pair [temp, index]

        for(int i=0; i<temperatures.length; i++){
            int t = temperatures[i];

            //loop is traversing back and poping all the element with lower temp values until the element is bigger than current element
            while(!stack.isEmpty() && t > stack.peek()[0]){
                int[] pair = stack.pop();
                result[pair[1]] = i - pair[1]; 
            }
            stack.push(new int[]{t,i});
        }
        return result;
    }
}