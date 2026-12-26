class Circle {
    double getCircleArea() {
        double radius = 5;
        double pi = 3.14;
        double area = pi * radius * radius;
        return area;
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        double result = c.getCircleArea();

        System.out.println("Circle Area: " + result);
    }
}
