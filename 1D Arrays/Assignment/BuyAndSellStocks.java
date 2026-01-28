
public class BuyAndSellStocks {
    public static void main(String[] args) {
        int prices[] = { 7, 1, 5, 3, 6, 4 };
        int prices1[] = { 7, 6, 4,  3, 1 };
        System.out.println("Max Profit: "+getMaxProfit(prices1));
    }

    public static int getMaxProfit(int arr[]) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<buyPrice)
            buyPrice=arr[i];
            else{
                int profit = arr[i]-buyPrice;
                maxProfit = Math.max(maxProfit,profit);
            }
        }
        return maxProfit;
    }
}
