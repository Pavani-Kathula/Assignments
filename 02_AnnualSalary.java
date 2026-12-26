class AnnualSalary {
    void calculateAnnualSalary(int monthlySalary) {
        int annualSalary = monthlySalary * 12;
        System.out.println("Annual Salary: " + annualSalary);
    }

    public static void main(String[] args) {
        AnnualSalary a = new AnnualSalary();
        a.calculateAnnualSalary(25000);
    }
}
