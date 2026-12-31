// Last updated: 12/31/2026, 4:34:15 PM
class Solution {
    public int lengthOfLastWord(String s) {
        String str = s.strip();
        int i = str.length()-1;
        int counter = 0;

        while(i>=0 && str.charAt(i)!=' '){
            counter++;
            i--;
        }
        return counter;
    }
}