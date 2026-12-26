class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int k=nums.length;
        int r=k-1;
        int right=r;
        int[] result=new int[k];
        while(left<=right){
            int powleft=nums[left]*nums[left];
            int powright=nums[right]*nums[right];
            if(powleft>=powright){
                result[r]=powleft;
                r--;
                left++;
            }else{
                result[r]=powright;
                r--;
                right--;
            }
        }
        return result;
    }
}