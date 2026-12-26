class WorkingHours {
    int calculateWorkingHours(int days, int hoursPerDay) {
        return days * hoursPerDay;
    }

    public static void main(String[] args) {
        WorkingHours w = new WorkingHours();
        int result = w.calculateWorkingHours(22, 8);
        System.out.println("Total Working Hours: " + result);
    }
}
