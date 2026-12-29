class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0,zeros=0,best=0,length=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zeros++;
            }
            length++;
            while(zeros>k){
                if(nums[left]==0){
                    zeros--;
                }
                left++;
                length--;
            }
            best=Math.max(best,length);
        }
        return best;
    }
}