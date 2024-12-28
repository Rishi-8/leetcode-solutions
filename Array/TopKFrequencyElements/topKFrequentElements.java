class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int count = 1;
        int[] arrayCounts = Integer[k] 
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        for(int i: nums) {
            if(!map.containsKey(i)){
                map.put(i, 1);
                addInCounts(count);
                count = 1;
            }
            else{
                map.put(i, map.get(i) + 1);
                count++;
            }
        }
    }

    void addInCounts(int num){
        for(int i=0; i<arrayCounts.length; i++){
            if(i < num) {
                for(j=i; j<arrayCounts.length; j++){
                    int temp = arrayCounts[i];
                    arrayCounts[i] = num;
                    num = temp;
                }
                return;
            }
        }
    }
}