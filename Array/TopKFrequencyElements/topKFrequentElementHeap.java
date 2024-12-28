class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();

        for(int i: nums) {
            counts.put(i, counts.getOrDefault(i, 0) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> counts.get(b) - counts.get(a));

        for(int key : counts.keySet()){
            maxHeap.add(key);
        }

        int res[] = new int[k];

        for(int i=0; i<k; i++){
            res[i] = maxHeap.poll();
        }

        return res;
    }
}