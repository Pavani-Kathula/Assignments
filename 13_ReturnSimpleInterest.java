class SimpleInterest {
    double getSimpleInterest() {
        double principal = 10000;
        double rate = 5;
        double time = 2;
        double si = (principal * rate * time) / 100;
        return si;
    }

    public static void main(String[] args) {
        SimpleInterest s = new SimpleInterest();
        double result = s.getSimpleInterest();

        System.out.println("Simple Interest: " + result);
    }
}
