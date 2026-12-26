class Product {
    void generateBill() {
        double price = 1000;
        int quantity = 3;
        double discount = 10;

        double total = price * quantity;
        double discountAmount = total * discount / 100;
        double finalBill = total - discountAmount;

        System.out.println("Total Amount: " + total);
        System.out.println("Discount: " + discountAmount);
        System.out.println("Final Bill: " + finalBill);
    }

    public static void main(String[] args) {
        Product p = new Product();
        p.generateBill();
    }
}
