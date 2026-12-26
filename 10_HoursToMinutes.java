class HoursToMinutes {
    int convertToMinutes(int hours) {
        return hours * 60;
    }

    public static void main(String[] args) {
        HoursToMinutes h = new HoursToMinutes();
        int result = h.convertToMinutes(3);
        System.out.println("Minutes: " + result);
    }
}
