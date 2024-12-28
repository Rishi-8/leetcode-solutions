class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for(int num: nums){
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> countsList = new ArrayList<>(counts.entrySet());
        countsList.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        Map<Integer, Integer> sortedCounts = new LinkedHashMap<>();
        for (Map.Entry<Integer, Integer> entry : countsList.subList(0, k)) {
            sortedCounts.put(entry.getKey(), entry.getValue());
        }

        return sortedCounts.keySet().stream().mapToInt(Integer::intValue).toArray();
    }
}