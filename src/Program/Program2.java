package Program;


import java.sql.*;
import java.util.Scanner;
public class Program2 {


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
	                    "jdbc:mysql://localhost:3306/janbatch?user=root&password=root");
	            System.out.println("Connection is established");

	            // Delete Query
	            String sql = "Delete from batches where id = ?";

	            // create a prepared statement medium
	            psmt = conn.prepareStatement(sql);

	            System.out.println("Enter the batch id to be deleted");
	            int id = sc.nextInt();

	            psmt.setInt(1, id);

	            // Deleting the rows
	            int rowAffected = psmt.executeUpdate();
	            System.out.println(rowAffected + " rows deleted");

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
	        }
	    }
	}

