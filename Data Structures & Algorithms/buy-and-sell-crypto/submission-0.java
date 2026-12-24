class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = Integer.MIN_VALUE;
        int minPrice = Integer.MAX_VALUE;
        int profit = 0;
        for(int price : prices){
            minPrice = Math.min(minPrice,price);
            profit = price - minPrice;
            maxProfit = Math.max(maxProfit,profit);
        }

        return maxProfit;
    }
}
