class FinalPrice {
    double calculateFinalPrice(double price, double discount) {
        return price - (price * discount / 100);
    }

    public static void main(String[] args) {
        FinalPrice p = new FinalPrice();
        double result = p.calculateFinalPrice(2000, 10);
        System.out.println("Final Price: " + result);
    }
}
