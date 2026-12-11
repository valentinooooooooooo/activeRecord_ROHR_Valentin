import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static Connection instance = null;

    private static String userName = "root";
    private static String password = "";
    private static String serverName = "127.0.0.1";
    private static String portNumber = "3306";
    private static String tableName = "personne";
    private static String dbName = "testpersonne";

    static synchronized Connection getConnection() throws SQLException {
        if (instance == null) {

            Properties connectionProps = new Properties();
            connectionProps.put("user", userName);

            connectionProps.put("password", password);

            String urlDB = "jdbc:mysql://" + serverName + ":";
            urlDB += portNumber + "/" + dbName;
            instance = DriverManager.getConnection(urlDB, connectionProps);
        }
        return instance;
    }

    public static synchronized void setNomDB(String nomDB) {
        dbName = nomDB;
        instance = null;
    }


}
