package com.ecommerce.db;

import java.sql.*;

public class ProductServiceDB {

    // Add Product
    public void addProduct(Product p) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, p.getId());
        ps.setString(2, p.getName());
        ps.setString(3, p.getCategory());
        ps.setDouble(4, p.getPrice());
        ps.setInt(5, p.getSalesCount());

        ps.executeUpdate();
        System.out.println("Product Added Successfully!");
        con.close();
    }

    // Update Price
    public void updatePrice(int id, double price) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE products SET price=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, price);
        ps.setInt(2, id);

        ps.executeUpdate();
        System.out.println("Price Updated!");
        con.close();
    }

    // Delete Product
    public void deleteProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM products WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Product Deleted!");
        con.close();
    }

    // Search by Category
    public void searchByCategory(String category) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM products WHERE category=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, category);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("category") + " | ₹" +
                    rs.getDouble("price") + " | Sales: " +
                    rs.getInt("sales_count"));
        }
        con.close();
    }

    // Top Selling
    public void topSelling() throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM products ORDER BY sales_count DESC LIMIT 5";
        ResultSet rs = con.createStatement().executeQuery(sql);

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                    rs.getString("name") + " | ₹" +
                    rs.getDouble("price") + " | Sales: " +
                    rs.getInt("sales_count"));
        }
        con.close();
    }

    // Order by Price
    public void orderByPrice() throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM products ORDER BY price ASC";
        ResultSet rs = con.createStatement().executeQuery(sql);

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                    rs.getString("name") + " | ₹" +
                    rs.getDouble("price"));
        }
        con.close();
    }
}