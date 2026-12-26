class FuelCost {
    double calculateFuelCost(double fuelPrice, double litres) {
        return fuelPrice * litres;
    }

    public static void main(String[] args) {
        FuelCost f = new FuelCost();
        double result = f.calculateFuelCost(105.50, 10);
        System.out.println("Total Fuel Cost: " + result);
    }
}
