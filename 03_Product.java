class Product {
    static void displayProduct() {
        System.out.println("Product Name: Laptop");
        System.out.println("Product Price: 50000");
    }

    {
        displayProduct();
    }

    public static void main(String[] args) {
        Product p = new Product();
    }
}
