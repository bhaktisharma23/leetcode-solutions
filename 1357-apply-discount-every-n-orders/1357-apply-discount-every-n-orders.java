class Cashier {
    private int n;
    private int discount;
    private int count;
    private int[] priceOf;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.priceOf = new int[201]; 
        for (int i = 0; i < products.length; i++) {
            priceOf[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;
        for (int i = 0; i < product.length; i++) {
            total += (double) priceOf[product[i]] * amount[i];
        }
        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }
        return total;
    }
}