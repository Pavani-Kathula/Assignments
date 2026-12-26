class Temperature {
    void convertTemperature() {
        double celsius = 30;
        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Fahrenheit: " + fahrenheit);
    }

    public static void main(String[] args) {
        Temperature t = new Temperature();
        t.convertTemperature();
    }
}
