class PrintingCost {
    int calculatePrintingCost(int costPerPage, int numberOfPages) {
        return costPerPage * numberOfPages;
    }

    public static void main(String[] args) {
        PrintingCost p = new PrintingCost();
        int result = p.calculatePrintingCost(5, 40);
        System.out.println("Printing Cost: " + result);
    }
}
