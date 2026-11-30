class Solution {
    public int maxProfit(int[] prices) {
        int l=0;
        int profit=0;
        for(int r=1;r<prices.length;r++){
            if(prices[l]<prices[r]) {
                int cp=prices[r]-prices[l];
                if(profit<cp) profit = cp;
            }
            else{
                l=r;
            }
        }
        return profit;
    }
}