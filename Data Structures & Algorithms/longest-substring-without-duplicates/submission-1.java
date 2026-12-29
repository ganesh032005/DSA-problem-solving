class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0,best=0,length=0;
        char[] ch=s.toCharArray();
        HashSet<Character> set=new HashSet<>();
        for(int right=0;right<ch.length;right++){
            while(set.contains(ch[right])){
                set.remove(ch[left]);
                left++;
                length--;
            }
            set.add(ch[right]);
            length++;
            best=Math.max(best,length);
        }
        return best;
    }
}
