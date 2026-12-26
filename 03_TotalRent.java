class TotalRent {
    int calculateRent(int rentPerDay, int numberOfDays) {
        return rentPerDay * numberOfDays;
    }

    public static void main(String[] args) {
        TotalRent r = new TotalRent();
        int result = r.calculateRent(800, 5);
        System.out.println("Total Rent: " + result);
    }
}
