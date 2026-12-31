// Last updated: 12/31/2026, 4:32:53 PM
class Solution {
    static boolean recursion(int i ,int num ,double compare){
        if(num == Math.pow(4,i)){
            return true;
        }
        compare = Math.pow(4,i);
        if(num<compare){
            return false;
        }
        i++;
        return recursion(i,num,compare);

    }
    public boolean isPowerOfFour(int n) {
        if(n<=0){
            return false;
        }
        double compare = 0;
        int i = 0;
        compare = Math.pow(4,i);
        i++;
        if(n==compare){
            return true;
        }
        if(n<compare){
            return false;
        }
        return recursion(i,n,compare);
    }
}