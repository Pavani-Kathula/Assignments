class Student {
    void studentInfo() {
        String name = "Pavani";
        int age = 21;
        int rollNo = 101;
        String branch = "CSE";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Branch: " + branch);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.studentInfo();
    }
}
