class RectangleArea {
    void calculateArea(int length, int breadth) {
        int area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    public static void main(String[] args) {
        RectangleArea r = new RectangleArea();
        r.calculateArea(10, 5);
    }
}
