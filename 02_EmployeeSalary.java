class Employee {
    void employeeSalary() {
        double basic = 25000;
        double hra = 5000;
        double da = 3000;
        double total = basic + hra + da;

        System.out.println("Total Salary: " + total);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.employeeSalary();
    }
}
