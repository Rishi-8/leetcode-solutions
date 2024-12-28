class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        for(int i=0; i<temperatures.length; i++){
            if(i==temperatures.length-1){
                temperatures[i] = 0;
                break;
            } 
            int j=i+1;
            int currTemp = 0;
            while(temperatures[i]>=temperatures[j]){
                if(j==temperatures.length-1 && temperatures[i]>=temperatures[j]) break;
                j++;
            }
            if(temperatures[j]<=temperatures[i]) currTemp = 0;
            else{
                currTemp = j - i;
            }
            temperatures[i] = currTemp;
        }
        return temperatures;
    }
}