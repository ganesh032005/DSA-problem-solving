class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0,sum=0,best=Integer.MAX_VALUE,length=0;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
            length++;
            while(sum>=target){
                if(sum>=target){
                    best=Math.min(best,length);
                }
                sum-=nums[left];
                left++;
                length--;
                
            }
        }
        if(best!=Integer.MAX_VALUE){
            return best;
        }
        return 0;
    }
}