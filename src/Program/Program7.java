package Program;

import java.sql.*;
import java.util.Scanner;
public class Program7 {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Connection conn = null;
	        PreparedStatement psmt = null;

	        try {

	            // Loading the driver
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            System.out.println("Driver is loaded");

	            // Establishing the connection
	            conn = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/Janbatch?user=root&password=Hariom");
	            System.out.println("Connection is established");

	            // Update Query
	            String sql = "UPDATE batches SET `Student_count` = ? WHERE name = ?";

	            // Create PreparedStatement
	            psmt = conn.prepareStatement(sql);

	            System.out.println("Enter the batch name and new count:");

	            String name = sc.next();
	            int newCount = sc.nextInt();

	            psmt.setInt(1, newCount);
	            psmt.setString(2, name);

	            // Updating the row
	            int rowAffected = psmt.executeUpdate();
	            System.out.println(rowAffected + " rows updated");

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {

	            // Close the connections
	            sc.close();

	            try {
	                psmt.close();
	                conn.close();
	            } catch (Exception e) {
	                e.printStackTrace();
	            }

	            System.out.println("Close the connections");
	        }
	    }

}
