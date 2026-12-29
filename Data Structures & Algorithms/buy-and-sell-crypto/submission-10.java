class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int l = 0;
        for(int i=0;i<prices.length;i++)
        {
            res = Math.max(res, prices[i] - prices[l]);
            if(prices[i]<prices[l]) l=i;
        }
        return res;
    }
}
