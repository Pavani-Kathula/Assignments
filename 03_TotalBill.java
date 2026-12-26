class TotalBill {
    void calculateBill(int price, int quantity) {
        int total = price * quantity;
        System.out.println("Total Bill: " + total);
    }

    public static void main(String[] args) {
        TotalBill b = new TotalBill();
        b.calculateBill(200, 3);
    }
}
