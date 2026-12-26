class Test {
    static void staticMethod() {
        System.out.println("Static method called");
    }

    void nonStaticMethod() {
        System.out.println("Non-static method called");
    }

    static {
        staticMethod();

        // This direct call causes a compilation error:
        // nonStaticMethod();

        // A non-static method can be called using an object:
        Test t = new Test();
        t.nonStaticMethod();
    }

    public static void main(String[] args) {
        System.out.println("Main method");
    }
}
