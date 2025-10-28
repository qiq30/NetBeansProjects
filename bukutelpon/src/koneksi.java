import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {
    private static Connection mysqlkonek;

    public static Connection koneksiDB() throws SQLException {
        if (mysqlkonek == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/bukutelpon"; 
                String user = "root";
                String pass = "";
                mysqlkonek = DriverManager.getConnection(url, user, pass);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Gagal koneksi: " + e.getMessage());
            }
        }
        return mysqlkonek;
    }
}
