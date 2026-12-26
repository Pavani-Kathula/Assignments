class Percentage {
    void calculatePercentage() {
        int totalMarks = 500;
        int obtainedMarks = 425;
        double percentage = (obtainedMarks * 100.0) / totalMarks;

        System.out.println("Percentage: " + percentage + "%");
    }

    public static void main(String[] args) {
        Percentage p = new Percentage();
        p.calculatePercentage();
    }
}
