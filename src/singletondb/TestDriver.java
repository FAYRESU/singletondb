package singletondb;

public class TestDriver {

    public static void main(String[] args) {
        // Create an instance of ProductSingleton using the singleton pattern
        ProductSingleton p1 = ProductSingleton.getInstance();
        
        // Set product details
        p1.setProduct("P003", "Iphone 18", 29900);
        
        // Display product details
        p1.showProduct();  // Corrected method name
        
        // Insert a new product
        p1.insertProduct("P005", "Switch2", 19800);
        
        // Uncomment to test the getProductName method (Optional)
        // String p_name = p1.getProductName("P003");
        // System.out.println("Product Name: " + p_name);
    }
}
