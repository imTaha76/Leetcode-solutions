// Last updated: 12/31/2026, 4:34:35 PM
class Solution {
    public int strStr(String haystack, String needle) {
        if(haystack.contains(needle)){
        return haystack.indexOf(needle);
        }
        else{
            return -1;
        }
    }
}