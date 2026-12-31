// Last updated: 12/31/2026, 4:32:50 PM
class Solution {
    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder();
        int i = s.length()-1;
        while(i>=0){
            if (Character.toLowerCase(s.charAt(i)) == 'a' || 
    Character.toLowerCase(s.charAt(i)) == 'e' || 
    Character.toLowerCase(s.charAt(i)) == 'i' || 
    Character.toLowerCase(s.charAt(i)) == 'o' || 
    Character.toLowerCase(s.charAt(i)) == 'u'){
                sb.append(s.charAt(i));
            }
            i--;
        }

        //now sb contains a string of all the vowels present in String s

        sb = sb.reverse();

        StringBuilder result = new StringBuilder(s);
        int j = s.length() - 1;

       int k = 0;

while (j >= 0) {

    if (Character.toLowerCase(s.charAt(j)) == 'a' ||
        Character.toLowerCase(s.charAt(j)) == 'e' ||
        Character.toLowerCase(s.charAt(j)) == 'i' ||
        Character.toLowerCase(s.charAt(j)) == 'o' ||
        Character.toLowerCase(s.charAt(j)) == 'u') {

        result.setCharAt(j, sb.charAt(k));
        k++;
    }

    j--;
}
        return result.toString();
    }
}