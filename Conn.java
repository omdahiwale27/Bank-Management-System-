import java.sql.*;

public class Conn {
    public Connection c;
    public Statement s;

    public Conn() {
        try {
            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem", "root", "Omdahiwale@321");

            // Create statement object
            s = c.createStatement();

            System.out.println("✅ Database Connected");
        } catch (Exception e) {
            System.out.println("❌ Connection Failed: " + e);
        }
    }
}

