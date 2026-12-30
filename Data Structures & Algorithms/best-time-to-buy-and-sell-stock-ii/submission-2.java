class Solution {
    public int maxProfit(int[] prices) {

        int totProfit = 0;

        for(int i = 0; i < prices.length-1; i++)
        {
            if(prices[i+1] - prices[i] > 0)
                totProfit = totProfit + prices[i+1] - prices[i];
        }
        return totProfit;
    }
}