// Last updated: 12/31/2026, 4:32:44 PM
class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int i = 0;
        int j = 0;
        while(i<n){
        char currentchar = chars[i];
        int counter = 0;
            while(i < n && chars[i] == currentchar ){
                counter++;
                i++;
            }
            chars[j] = currentchar;
            j++;
            if(counter>1){
                String countstr = String.valueOf(counter);
                for(char digit : countstr.toCharArray()){
                    if(j<n){

                    chars[j] = digit;
                    j++;
                    }
                }
            }
            

        }



        return j;
    }
}