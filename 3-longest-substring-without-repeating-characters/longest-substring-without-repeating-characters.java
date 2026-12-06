class Solution {
    public int lengthOfLongestSubstring(String s) {
            HashSet<Character> ss=new HashSet<>();
            int left=0,maxlen=0;
            for(int right=0;right<s.length();right++){
                while(ss.contains(s.charAt(right))){
                    ss.remove(s.charAt(left));
                    left++;
                }
                ss.add(s.charAt(right));
                maxlen=Math.max(maxlen,right-left+1);
            }
            return maxlen;
    }
}