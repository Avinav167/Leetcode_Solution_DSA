class Solution {
    public boolean isSubsequence(String s, String t) {
        int slow=0;
        int fast=0;
        int count=0;
        while(slow<s.length() && fast<t.length()){
            if(s.charAt(slow)!=t.charAt(fast)){
                fast++;
            }
            else{
                slow++;
                fast++;
                count++;
            }
        }
        return count==s.length();
    }
}