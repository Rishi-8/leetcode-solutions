import java.util.Arrays;

class Solution {
    public int trap(int[] height) {
        int[] maxL = new int[height.length];
        int[] maxR = new int[height.length];
        int[] minLR = new int[height.length];

        int currMaxL = 0;
        for(int i=0; i<height.length; i++){
            if(i==0){
                maxL[i] = currMaxL;
                continue;
            }
            currMaxL = Math.max(currMaxL, height[i-1]);
            maxL[i] = currMaxL;
        }

        int currMaxR = 0;
        for(int i=height.length-1; i>=0; i--){
            if(i==height.length-1){
                maxR[i] = currMaxR;
                continue;
            }
            currMaxR = Math.max(currMaxR, height[i+1]);
            maxR[i] = currMaxR;
        }

        int waterTrapped = 0;
        for(int i=0; i<height.length; i++){
            minLR[i] = Math.min(maxL[i], maxR[i]);
            int waterAtPosition = minLR[i] - height[i];
            if(waterAtPosition >= 0){
                waterTrapped += waterAtPosition;
            }
        }

        return waterTrapped;
    }
}