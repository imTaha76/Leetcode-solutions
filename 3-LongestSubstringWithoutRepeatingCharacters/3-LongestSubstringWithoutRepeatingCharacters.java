// Last updated: 12/31/2026, 4:34:56 PM
class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> map = new HashSet<>();
        int left = 0;
        int maxlength = 0;
        for(int right = 0; right<s.length();right++){
            while(map.contains(s.charAt(right))){
                map.remove(s.charAt(left));
                left++;
            }
            map.add(s.charAt(right));
            maxlength = Math.max(maxlength , right - left + 1);
        }
        return maxlength;
    }
}