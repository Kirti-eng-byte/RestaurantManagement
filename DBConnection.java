import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/restaurantdb",
            "root",
            "kishukol09"
            );

            return con;

        } catch (Exception e) {
           javax.swing.JOptionPane.showMessageDialog(null,e);
            return null;
        }
    }
}
