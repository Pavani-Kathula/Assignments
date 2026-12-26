class TotalSalary {
    double getTotalSalary() {
        double basic = 25000;
        double hra = 5000;
        double da = 3000;
        double total = basic + hra + da;
        return total;
    }

    public static void main(String[] args) {
        TotalSalary s = new TotalSalary();
        double result = s.getTotalSalary();

        System.out.println("Total Salary: " + result);
    }
}
