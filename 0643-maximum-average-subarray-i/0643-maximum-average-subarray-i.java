class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double windowsum=0;
        double windowavg=0;
        for(int i=0;i<k;i++){
            windowsum+=nums[i];
            windowavg=windowsum/k;
        }
        double maxavg=windowavg;
        for(int i=k;i<nums.length;i++){
            windowsum+=nums[i]-nums[i-k];
            windowavg=windowsum/k;
            maxavg=Math.max(windowavg,maxavg);
        }
        return maxavg;
    }

}