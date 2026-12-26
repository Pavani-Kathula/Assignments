class TravelExpenses {
    void calculateTravelExpenses(int busFare, int foodExpenses, int hotelCharges) {
        int total = busFare + foodExpenses + hotelCharges;
        System.out.println("Total Travel Expenses: " + total);
    }

    public static void main(String[] args) {
        TravelExpenses t = new TravelExpenses();
        t.calculateTravelExpenses(500, 300, 1000);
    }
}
