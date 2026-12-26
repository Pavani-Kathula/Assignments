class Cube {
    int getCube() {
        int number = 3;
        int cube = number * number * number;
        return cube;
    }

    public static void main(String[] args) {
        Cube c = new Cube();
        int result = c.getCube();

        System.out.println("Cube: " + result);
    }
}
