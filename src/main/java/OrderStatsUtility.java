public class OrderStatsUtility {
    public static void main(String[] args){
        String storeName = "Refresh Coffee co.";
        double[] order ={50.2,25.00,12.25,45.7,35.7};
        double sum = calculateTotal(order);
        double average = calculateAverage(order);
        double highest = findHigh(order);

        System.out.println("=== " + storeName + " ===");
        System.out.println("Orders processed: " + order.length);
        System.out.println("Total revenue: $" + sum);
        System.out.println("Average order: $" + average);
        System.out.println("Highest order: $" + highest);
    }

    public static double calculateTotal(double[] prices) {
        double total = 0.0;
        for (double price : prices) {
            total += price;
        }
        return total;
    }

    public static double calculateAverage(double[]prices){
        if(prices.length==0){
            return 0.0;
        }
        return calculateTotal(prices)/prices.length;
    }

    public static double findHigh(double[]prices){
        double max=prices[0];
        for(int i =1; i<=prices.length-1; i++){
            if(prices[i]>max) {
                max = prices[i];
            }
        }
            return max;
    }
}