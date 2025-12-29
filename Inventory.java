import java.util.ArrayList;
import java.util.Iterator;
import java.sql.*;

public class Inventory {
	
	/*
	 * USE konbini_db;
CREATE TABLE IF NOT EXISTS products (
    name VARCHAR(100),
    price INT,
    type VARCHAR(20),       -- "Drink" 또는 "Food"
    specific_value INT      -- 용량 또는 칼로리
);
	 */
	
	
	private final String DB_URL = "jdbc:mysql://localhost:3306/konbini_db";
	private final String DB_USER = "root";
	private final String DB_PASS = "";
	
	ArrayList<Product> stockList;
	
	public Inventory() {
		this.stockList = new ArrayList<>();
	}
	
	public void addProduct(Product product) {
		this.stockList.add(product);
		System.out.println("< Inventory > Product addition completed: " + product.getName());
	}
	
	public boolean removeProduct(String name) {
		Iterator<Product> iterator = stockList.iterator();
		
		while (iterator.hasNext()) {
				Product product = iterator.next();
				if (product.getName().equals(name)) {
					iterator.remove();
					System.out.println("< Inventory > Product deletion completed: " + name);
					return true;
				}
		}
		System.out.println("< Inventory > Product deletion failed: No such product (" + name + ")");
		return false;
	}
	
	public Product findProduct(String name) {
		for (Product product : stockList) {
			if (product.getName().equals(name)) {
				return product;
			}
		}
		return null;
	}
	
	
	public String searchAll() {
		if (stockList.isEmpty()) {
			return "Empty Inventory.";
		}
		
		StringBuilder sb = new StringBuilder();
		sb.append("--- Current Inventory List ---\n");
		
		for (int i=0;i<stockList.size();i++) {
			Product p = stockList.get(i);
			sb.append(p.getInfo()).append("\n");
		}
		sb.append("------------------------------\n");
		return sb.toString();
	}
	
	public void saveInventoryMySQL() {
		System.out.println("< Inventory > Trying to save to MySQL DB...");
		
		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DELETE FROM products");//Clear old DB data
            }

            String sql = "INSERT INTO products (name, price, type, specific_value) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                for (Product p : stockList) {
                    pstmt.setString(1, p.getName());
                    pstmt.setInt(2, p.getPrice());

                    if (p instanceof Food) {
                        pstmt.setString(3, "Food");
                        pstmt.setInt(4, ((Food) p).getCalorie());
                    } else {
                        pstmt.setString(3, "Drink");
                        pstmt.setInt(4, ((Drink) p).getVolume());
                    }
                    pstmt.executeUpdate();//Write to DB
                }
            }
            System.out.println("< Inventory > DB Save Success!");

        } catch (SQLException e) {
            System.err.println("< Inventory > DB Save Failed: " + e.getMessage());
        }
		
	}
	
	public void loadInventoryMySQL() {
		System.out.println("< Inventory > Trying to load from MySQL DB...");
		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery("SELECT * FROM products")) {

	            stockList.clear(); 

	            while (rs.next()) {//Read from DB line by line
	                String name = rs.getString("name");
	                int price = rs.getInt("price");
	                String type = rs.getString("type");
	                int val = rs.getInt("specific_value");

	                if ("Food".equals(type)) {
	                    stockList.add(new Food(name, price, val));
	                } else if ("Drink".equals(type)) {
	                    stockList.add(new Drink(name, price, val));
	                }
	            }
	            System.out.println("< Inventory > DB Load Success! Total items: " + stockList.size());

	        } catch (SQLException e) {
	            System.err.println("< Inventory > DB Load Failed: " + e.getMessage());
	        }
	}
}
