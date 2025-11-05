import java.sql.*;

public class JDBCInsertDemo {
    public static void main(String[] args) {
        try {
            // Load the JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Connect to MySQL
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bcadb", "root", "pes2020mobile");
            System.out.println("Connection Successful");

            // Insert student data
            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO students(name, rollno) VALUES (?, ?)");
            pst.setString(1, "Priyansh Sharma");
            pst.setInt(2, 101);
            pst.executeUpdate();
            System.out.println("Record Inserted");
            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
