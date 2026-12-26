class StudentAge {
    int getAge() {
        int age = 21;
        return age;
    }

    public static void main(String[] args) {
        StudentAge s = new StudentAge();
        int result = s.getAge();

        System.out.println("Student Age: " + result);
    }
}
