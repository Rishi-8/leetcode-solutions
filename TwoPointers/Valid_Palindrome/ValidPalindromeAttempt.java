//my attempt
class Solution {
    public boolean isPalindrome(String s) {
        String reverse = "";
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        char[] sArray = s.toCharArray();
        for(char c: sArray){
            reverse = c + reverse;
        }
        if(reverse.equals(s)) return true;
        return false; 
    }
}
