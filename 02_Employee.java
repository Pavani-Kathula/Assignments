class Employee {
    void displayEmployee() {
        System.out.println("Employee Name: Ravi");
        System.out.println("Employee ID: 101");
        System.out.println("Department: HR");
    }

    {
        displayEmployee();
    }

    public static void main(String[] args) {
        Employee e = new Employee();
    }
}
