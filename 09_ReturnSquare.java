class Square {
    int getSquare() {
        int number = 5;
        int square = number * number;
        return square;
    }

    public static void main(String[] args) {
        Square s = new Square();
        int result = s.getSquare();

        System.out.println("Square: " + result);
    }
}
