class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int count=0;
        int left=0;
        int right=people.length-1;
        while(left<=right){
            if(left==right){
                return count+1;
            }
            int total=people[left]+people[right];
            if(total==limit || total<limit){
                count++;
                left++;
                right--;
            }else if(total>limit){
                count++;
                right--;
            }
        }
        return count;
    }
}