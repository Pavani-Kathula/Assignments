class FinalBill {
    double getFinalBill() {
        double price = 2000;
        int quantity = 2;
        double discount = 10;

        double total = price * quantity;
        double discountAmount = total * discount / 100;
        double finalAmount = total - discountAmount;

        return finalAmount;
    }

    public static void main(String[] args) {
        FinalBill b = new FinalBill();
        double result = b.getFinalBill();

        System.out.println("Final Bill: " + result);
    }
}
