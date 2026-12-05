class Solution {
    public int maxProfit(int[] prices) {
        
        int lowestPrice = prices[0];
        
        int maxProfit = 0;

        for (int day = 1; day < prices.length; day++) {

             int potentialProfit = prices[day] - lowestPrice;

             maxProfit = Math.max(maxProfit, potentialProfit);

             lowestPrice = Math.min(lowestPrice, prices[day]);
        }

        return maxProfit;
    }
}




