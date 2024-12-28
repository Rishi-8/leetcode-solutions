class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for {int num: nums}{
            set.add(num);
        }

        int longest = 0;
        for(int num: set){
            //This is starting of each sequence
            //if there is no num-1 then num is the start of a sequence
            if(!set.contains(num-1)){
                length = 1;
                while(set.contains(num + length)){
                    lenght++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}