// Last updated: 12/31/2026, 4:33:28 PM
class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }

        HashMap<Character , Character> table = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            if(!table.containsKey(s.charAt(i)) && !table.containsValue(t.charAt(i))){
                char a = s.charAt(i);
                char b = t.charAt(i);
                table.put(a , b);
            }
        }

        //checking
        StringBuilder str = new StringBuilder();
        for(int j = 0; j<t.length();j++){
            str.append(String.valueOf(table.get(s.charAt(j))));
        }

        if(str.toString().equals(t)){
            return true;
        }
        else{
            return false;
        }
    }
}