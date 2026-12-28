class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int result[]=new int[nums.length];
        int position=nums.length-1;
        while(left<=right){
            if(Math.abs(nums[left])<Math.abs(nums[right])){
                result[position]=nums[right]*nums[right];
                position--;
                right--;
            }
            else{
                result[position]=nums[left]*nums[left];
                position--;
                left++;
            }
        }
        return result;
    }
}