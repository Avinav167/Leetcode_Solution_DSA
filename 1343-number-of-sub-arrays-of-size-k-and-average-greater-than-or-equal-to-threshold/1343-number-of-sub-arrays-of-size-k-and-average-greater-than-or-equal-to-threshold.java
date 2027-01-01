class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int windowsum=0;
        double windowavg=0;
        int count=0;
        for(int i=0;i<k;i++){
            windowsum+=arr[i];
            windowavg=windowsum/k;
        }
        if(windowavg>=threshold){
            count++;
        }
        for(int i=k;i<arr.length;i++){
            windowsum+=arr[i]-arr[i-k];
            if(windowsum>=k*threshold){
                count++;
            }
        }
        return count;
    }
}