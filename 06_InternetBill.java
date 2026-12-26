class InternetBill {
    int calculateInternetBill(int monthlyCharge, int extraUsageCharge) {
        return monthlyCharge + extraUsageCharge;
    }

    public static void main(String[] args) {
        InternetBill b = new InternetBill();
        int result = b.calculateInternetBill(599, 100);
        System.out.println("Internet Bill: " + result);
    }
}
