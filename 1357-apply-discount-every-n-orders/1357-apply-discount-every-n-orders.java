class Cashier {
    private final int n, keep;
    private final int[] price = new int[201];
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.keep = 100 - discount;
        for (int i = 0; i < products.length; i++) price[products[i]] = prices[i];
    }

    public double getBill(int[] product, int[] amount) {
        long bill = 0;
        for (int i = 0; i < product.length; i++) bill += (long) price[product[i]] * amount[i];
        if (++count == n) {
            count = 0;
            return bill * keep / 100.0;
        }
        return bill;
    }
}
