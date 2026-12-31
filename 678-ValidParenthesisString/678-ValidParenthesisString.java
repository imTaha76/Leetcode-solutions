// Last updated: 12/31/2026, 4:32:41 PM
class Solution {
    public boolean checkValidString(String s) {

        Deque<Integer> star = new ArrayDeque<>();

       
        Deque<Integer> parenthesis = new ArrayDeque<>();

        
        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                parenthesis.push(i);
            }

           
            else if (s.charAt(i) == ')') {

                if (!parenthesis.isEmpty()) {
                   
                    parenthesis.pop();
                }
                else if (!star.isEmpty()) {
                   
                    star.pop();
                }
                else {
                    
                    return false;
                }
            }

            else if (s.charAt(i) == '*') {
                star.push(i);
            }
        }

        while (!parenthesis.isEmpty() && !star.isEmpty()) {

            if (parenthesis.peek() < star.peek()) {
                parenthesis.pop();
                star.pop();
            }
            else {
        
                return false;
            }
        }

        return parenthesis.isEmpty();
    }
}
