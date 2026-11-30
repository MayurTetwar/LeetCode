class Cashier {
    int idx;
    HashMap<Integer,Integer> map;
    int n;
    int discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        map=new HashMap<>();
        idx=0;
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double ans=0;
        idx++;
        for(int i=0;i<product.length;i++){
            int price=map.get(product[i]);
            ans+=1.0*price*amount[i];
        }
        if(idx%n==0)return (ans*(100-discount)/100);
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */