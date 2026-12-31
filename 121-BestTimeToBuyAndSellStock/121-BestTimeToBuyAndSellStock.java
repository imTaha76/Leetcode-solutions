// Last updated: 12/31/2026, 4:33:57 PM
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int minprice = Integer.MAX_VALUE;
        int profit = Integer.MIN_VALUE;
        
        for(int i = 0; i+1<=n-1;i++){
            minprice = Math.min(minprice , prices[i]);
            if(prices[i+1] - Math.min(minprice ,prices[i]) >= profit){
                profit = prices[i+1] - Math.min(minprice , prices[i]);
            }
        }
        if(profit < 0){
            return 0;
        }  
        return profit;
    }
}