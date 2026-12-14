class Solution {
    public int maxProfit(int[] prices) {
        int right = 0;
        int min = prices[0];
        int max = prices[right];

        int bestTime = 0;

        while(right < prices.length){
            if(prices[right] < min){
                min = prices[right];
                max = prices[right];
            }else if(max < prices[right]){
                max = prices[right];
            }

            right++;
            int diff = max - min;
            if(diff > bestTime){
                bestTime = diff;
            }
        }
         
        return bestTime;
    }
}
