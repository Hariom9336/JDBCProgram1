package Program;

import java.sql.*;
import java.util.Scanner;
public class Program4 {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Connection conn = null;
	        PreparedStatement psmt = null;

	        try {

	            // loading the driver
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            System.out.println("Driver is loaded");

	            // Establishing the connection
	            conn = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/janbatch?user=root&password=Hariom");
	            System.out.println("Connection is established");

	            // Update Query
	            String sql = "update batches set count = ? where name = ?";

	            // create a prepared statement medium
	            psmt = conn.prepareStatement(sql);

	            System.out.println("Enter the batch name and new count of the batch to be updated");

	            String name = sc.next();
	            int newCount = sc.nextInt();

	            psmt.setString(2, name);
	            psmt.setInt(1, newCount);

	            // Updating the rows
	            int rowAffected = psmt.executeUpdate();
	            System.out.println(rowAffected + " rows Updated");

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {

	            // Close the connections
	            sc.close();

	            try {
	                conn.close();
	                psmt.close();
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	            System.out.println("Close the connections");
	        }
	    }

}
