class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int maxprofit=0;
        int bestbuy=prices[0];
        int bestsell=Integer.MIN_VALUE;
        for(int i=1;i<n;i++){
            if(prices[i]<bestbuy){
                bestbuy=prices[i];
            }
            else{
               maxprofit=Math.max(maxprofit,prices[i]-bestbuy);
            }        

    }
    return maxprofit;
}
}
