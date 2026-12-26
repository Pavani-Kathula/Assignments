class SquarePerimeter {
    int calculateSquarePerimeter(int side) {
        return 4 * side;
    }

    public static void main(String[] args) {
        SquarePerimeter s = new SquarePerimeter();
        int result = s.calculateSquarePerimeter(5);
        System.out.println("Perimeter of Square: " + result);
    }
}
