class TriangleArea {
    double calculateTriangleArea(double base, double height) {
        return (base * height) / 2;
    }

    public static void main(String[] args) {
        TriangleArea t = new TriangleArea();
        double result = t.calculateTriangleArea(10, 6);
        System.out.println("Area of Triangle: " + result);
    }
}
