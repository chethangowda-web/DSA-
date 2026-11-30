class Cashier {
    HashMap<Integer , Integer> map;
    int n;
    int count = 0;
    int discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        map = new HashMap<>();
        for(int i = 0; i < products.length; i++){
            map.put(products[i] , prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;
        for(int i = 0; i < product.length; i++){
            total += map.get(product[i]) * amount[i];
        } 

        if(count % n == 0){
            total = total * (100 - discount) / 100.0;
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */