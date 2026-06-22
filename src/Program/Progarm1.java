package Program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class Progarm1 {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        Connection conn = null;
	        PreparedStatement pstmt = null;

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            System.out.println("The Driver is loading");

	            conn = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/Janbatch?user=root&password=Hariom");
	            System.out.println("The Connection is established");

	            String sql = "INSERT INTO batches VALUES (?, ?, ?)";
	            System.out.println("Query is Executed");

	            pstmt = conn.prepareStatement(sql);

	            System.out.println("Enter the batch id, name, count");

	            int id = sc.nextInt();
	            sc.nextLine();
	            String name = sc.nextLine();
	            int count = sc.nextInt();

	            pstmt.setInt(1, id);
	            pstmt.setString(2, name);
	            pstmt.setInt(3, count);

	            int rowAffected = pstmt.executeUpdate();
	            System.out.println(rowAffected + " rows inserted");

	        } catch (Exception e) {
	            e.printStackTrace();

	        } finally {

	            try {
	                pstmt.close();
	                conn.close();
	                sc.close();
	            } catch (SQLException e) {
	                e.printStackTrace();
	            }

	            System.out.println("Close the connection");
	        }
	    }
	}

