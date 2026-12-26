class TotalDistance {
    int calculateDistance(int speed, int time) {
        return speed * time;
    }

    public static void main(String[] args) {
        TotalDistance d = new TotalDistance();
        int result = d.calculateDistance(60, 2);
        System.out.println("Total Distance: " + result);
    }
}
