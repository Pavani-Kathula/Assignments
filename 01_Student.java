class Student {
    static void displayCollege() {
        System.out.println("College: Malla Reddy College of Engineering for Women");
    }

    static {
        displayCollege();
    }

    public static void main(String[] args) {
        // The static block runs automatically when the class is loaded.
    }
}
