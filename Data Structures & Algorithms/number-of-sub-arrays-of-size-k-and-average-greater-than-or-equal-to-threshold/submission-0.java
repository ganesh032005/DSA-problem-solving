class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int left=0,sum=0,count=0;
        int total=k*threshold;
        for(int right=0;right<arr.length;right++){
            sum+=arr[right];
            if(right-left+1==k){
                if(sum>=total){
                    count++;
                }
                sum-=arr[left];
                left++;
            }
        }
        return count;
    }
}