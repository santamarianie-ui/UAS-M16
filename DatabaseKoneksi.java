import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseKoneksi {

    private static Connection connection;

    public static Connection getConnection() {

        try {

            if (connection == null || connection.isClosed()) {

                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/nusantara_cyber",
                        "root",
                        "");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }
}