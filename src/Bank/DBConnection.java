package Bank;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=BankingSystem;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USER =
            "bankuser";

    private static final String PASSWORD =
            "Banking@123";

    public static Connection getConnection() {

        try {

            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD);

            System.out.println(
                    "Database Connected Successfully");

            return conn;

        } catch(Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}