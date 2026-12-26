class SwapNumbers {
    void swap(int a, int b) {
        System.out.println("Before Swapping: a = " + a + ", b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping: a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        SwapNumbers s = new SwapNumbers();
        s.swap(10, 20);
    }
}
