import java.sql.*;

public class JDBC {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bca_assignment";
    static final String USER = "root";
    static final String PASS = "zxcvbnm,./";

    public static void main(String[] args) {
        // Mandatory: Use your name in at least one variable. 
        String yourName_recordToInsert = "pratyaksh";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 1. Load the JDBC driver.
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 1. Establish a connection to the database.
            System.out.println("Connecting to the database...");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Connection Successful"); // [cite: 40]

            // 2. Create a PreparedStatement object for an INSERT query.
            String sql = "INSERT INTO students (name, roll_number) VALUES (?, ?)";
            pstmt = conn.prepareStatement(sql);

            // 3. Set the values for the hard-coded record and execute the command.]
            pstmt.setString(1, yourName_recordToInsert);
            pstmt.setInt(2, 23052);

            int rowsAffected = pstmt.executeUpdate();

            // Check if the insertion was successful
            if (rowsAffected > 0) {
                System.out.println("Record Inserted");
            }

        } catch (SQLException se) {
            se.printStackTrace(); // Handle JDBC errors
        } catch (ClassNotFoundException e) {
            e.printStackTrace(); // Handle driver not found error
        } finally {
            // Close resources in the finally block
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException se) {
                se.printStackTrace();
            }
        }
    }
}