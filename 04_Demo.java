class Demo {
    static void staticMethod() {
        System.out.println("Static method");
    }

    void nonStaticMethod() {
        System.out.println("Non-static method");
    }

    static {
        System.out.println("Static block");
        staticMethod();
    }

    {
        System.out.println("Non-static block");
        nonStaticMethod();
        staticMethod();
    }

    public static void main(String[] args) {
        System.out.println("Main method");
        Demo d = new Demo();
    }
}
