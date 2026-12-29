class Solution {
    public boolean isVowel(char ch){
        return ch=='a'|| ch=='e' || ch=='i'|| ch=='o'|| ch=='u' || 
        ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U';
    }
    public String reverseVowels(String s) {
        StringBuilder sb=new StringBuilder(s);
        int left=0;
        int right=sb.length()-1;
        while(left<right){
            if(!isVowel(sb.charAt(left))){
                left++;
            }
            else if(!isVowel(sb.charAt(right))){
                right--;
            }
            else{
                char temp=sb.charAt(left);
                sb.setCharAt(left,sb.charAt(right));
                sb.setCharAt(right,temp);
                left++;
                right--;
            }
        }
        return sb.toString();
    }
}