/**
 * 
 */
package application;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
/**
 * @author Rojhe
 *
 */
public class insert {

private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_CONNECTION = "jdbc:mysql://localhost:3306/Week10";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "*********";
    private User user; // Store user object
    
    public static Connection getDBConnection() {
        Connection connection = null;

        try {
            Class.forName(DB_DRIVER);
            System.out.println("Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
            return null; // Return null if driver not found
        }      

        try {
            connection = DriverManager.getConnection(DB_CONNECTION, DB_USER, DB_PASSWORD);
            System.out.println("Connection Successful");
            return connection;
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            e.printStackTrace();
            return null; // Return null if connection fails
        }
    }

    
    public static void in(User user) {

         Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            con = getDBConnection();
            con.setAutoCommit(false);
            
            String qry = "INSERT INTO week10_labwork_rojhea (full_name, email, address, position, gender, salary, start_Date, phone, education, relative, authorized, comments) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            pstmt = con.prepareStatement(qry, Statement.RETURN_GENERATED_KEYS);
            int counter = 1;
             
             // Set parameters
             pstmt.setString(counter++, user.getFullname());
                pstmt.setString(counter++, user.getEmail());
                pstmt.setString(counter++, user.getAddress());
                pstmt.setString(counter++, user.getPosition());
                pstmt.setString(counter++, user.getGender());
                pstmt.setDouble(counter++, user.getSalary());
                pstmt.setString(counter++, user.getStartDate());
                pstmt.setInt(counter++, user.getPhone());
                pstmt.setString(counter++, user.getEducation());
                pstmt.setString(counter++, user.getRelatives());
                pstmt.setString(counter++, user.getAuthorized());
                pstmt.setString(counter++, user.getComments());
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected);
            
            con.commit();
            System.out.println("Transaction committed successfully");
            
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                System.out.println("Generated ID: " + rs.getInt(1));
            }
            
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace(); // Print full stack trace for debugging
            
            if (con != null) {
                try {
                    con.rollback();
                    System.out.println("Transaction rolled back");
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (con != null) {
                try {
                    con.close();
                    System.out.println("Connection closed");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }
}
