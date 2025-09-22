package singletondb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductSingleton {
    private String product_id;
    private String product_name;
    private int product_price;
    private static ProductSingleton instance = null;

    private ProductSingleton() {
    }

    public static ProductSingleton getInstance() {
        if (instance == null) {
            instance = new ProductSingleton();
        }
        return instance;
    }

    public void showProduct() {
        System.out.println("Product ID: " + this.product_id);
        System.out.println("Product Name: " + this.product_name);
        System.out.println("Product Price: " + this.product_price);
    }

    public void setProduct(String p_id, String p_name, int p_price) {
        product_id = p_id;
        product_name = p_name;
        product_price = p_price;
    }

    public String getProductId() {
        return product_id;
    }

    public String getProductName() {
        return product_name;
    }

    public int getProductPrice() {
        return product_price;
    }

    // Insert a product
    public void insertProduct(String pid, String pname, int pprice) {
        String sql = "INSERT INTO Product (p_id, p_name, p_price) VALUES (?, ?, ?)";
        try (Connection myConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testing", "root", "");
             PreparedStatement myStmt = myConn.prepareStatement(sql)) {

            myStmt.setString(1, pid);
            myStmt.setString(2, pname);
            myStmt.setInt(3, pprice);

            int rowsAffected = myStmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Product inserted successfully!");
            } else {
                System.out.println("Product insertion failed.");
            }
        } catch (Exception exc) {
            exc.printStackTrace();
        }
    }

    // Get product name by product ID
    public String getProductName(String pid) {
        String productName = "";
        String sql = "SELECT p_name FROM product WHERE p_id = ?";
        
        try (Connection myConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testing", "root", "");
             PreparedStatement myStmt = myConn.prepareStatement(sql)) {

            myStmt.setString(1, pid);

            try (ResultSet myRs = myStmt.executeQuery()) {
                if (myRs.next()) {
                    productName = myRs.getString("p_name");
                }
            }

        } catch (Exception exc) {
            exc.printStackTrace();
        }
        return productName;
    }
}
