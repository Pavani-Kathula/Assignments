class SimpleInterest {
    void calculateInterest(int p, int t, int r) {
        int interest = (p * t * r) / 100;
        System.out.println("Simple Interest: " + interest);
    }

    public static void main(String[] args) {
        SimpleInterest s = new SimpleInterest();
        s.calculateInterest(10000, 2, 5);
    }
}
