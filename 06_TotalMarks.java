class TotalMarks {
    void calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        int total = m1 + m2 + m3 + m4 + m5;
        System.out.println("Total Marks: " + total);
    }

    public static void main(String[] args) {
        TotalMarks t = new TotalMarks();
        t.calculateTotal(85, 90, 78, 88, 92);
    }
}
