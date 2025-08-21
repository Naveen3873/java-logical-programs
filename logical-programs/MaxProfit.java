public class MaxProfit {
    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
        // output : 5
        int minPrice = Integer.MAX_VALUE; 
        int maxProfit = 0;
        for(int price : prices) {
            if(price < minPrice) minPrice = price;
            else maxProfit = Math.max(maxProfit, price - minPrice);
        }
        System.out.println("Max Profit : "+ maxProfit);
    }
}
