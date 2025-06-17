import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Demo {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // Step 1: Load Driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // Step 2: Connection URL
        String url = "jdbc:mysql://localhost:3306/unisoft";  // unisoft is database name
        String username = "root";  // XAMPP default user
        String password = "";      // XAMPP default password (empty)

        // Step 3: Connect
        Connection con = DriverManager.getConnection(url, username, password);
        System.out.println("Connection Created Successfully!");
        
        String sql= "INSERT INTO email_table (name ,email) VALUES ('varadha rajan' , 'varadha@gmail.com')";

        Statement stmt = con.createStatement();
        
        int rowsAffected = stmt.executeUpdate(sql);
        System.out.println(rowsAffected + " row(s) inserted.");
        
        stmt.close();
        con.close();
    }
}

