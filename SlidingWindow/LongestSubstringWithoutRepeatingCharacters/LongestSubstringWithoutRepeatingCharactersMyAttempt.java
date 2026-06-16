//Bruteforce approach
// time complexity: O(n2)
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longest = 0;

        for(int i=0; i<s.length(); i++){
            Set<Character> set = new HashSet<>();

            int temp = i;
            int subStringSize = 0;

            while(temp<s.length()){
                if(set.contains(s.charAt(temp))){
                    break;
                }
                set.add(s.charAt(temp));
                temp++;
                subStringSize++;
            }

            longest = Math.max(subStringSize, longest);
        }

        return longest;
    }
}