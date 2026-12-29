class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int l = 0;
        for(int i=0;i<prices.length;i++)
        {
            res = Math.max(res, prices[r] - prices[r]);
            if(prices[r]<prices[l]) l=r;
        }
        return res;
    }
}
