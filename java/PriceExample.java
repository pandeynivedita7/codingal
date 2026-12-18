public class PriceExample {
    public static void main(String[] args) {

        double[] prices = {3.45, 1.00, 2.25, 5.22, 4.50};

        for (int i = 0; i < prices.length; i += 2) {
            System.out.println(prices[i] - 1);
        }
    }
}/*
i = 0 → 3.45 - 1 = 2.45
i = 2 → 2.25 - 1 = 1.25
i = 4 → 4.50 - 1 = 3.50*/