class Cashier {
    private int n;
    private int discount;
    private int count;
    private int[] price;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.price = new int[201];
        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        long total = 0;
        for (int i = 0; i < product.length; i++) {
            total += (long) price[product[i]] * amount[i];
        }
        if (count % n == 0) {
            return total * (100 - discount) / 100.0;
        }
        return (double) total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */