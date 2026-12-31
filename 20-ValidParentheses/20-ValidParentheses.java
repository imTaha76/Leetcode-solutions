// Last updated: 12/31/2026, 4:34:45 PM
class Solution {
    public boolean isValid(String s) {
        if(s.length()%2!=0 || s.length() <2){
            return false;
        }
        Deque<Character> st = new ArrayDeque<>();
        for(char i : s.toCharArray()){
            if(st.isEmpty()){
                st.push(i);
            }
            else{
                if((st.peek() == '(' && i == ')') || (st.peek() == '{' && i == '}') || (st.peek() == '[' && i == ']')){
                    st.pop();
                }
                else{
                    st.push(i);
                }
            }
            
        }
            if(st.isEmpty()){
                return true;
            }
            else{
                return false;
            }
    }
}