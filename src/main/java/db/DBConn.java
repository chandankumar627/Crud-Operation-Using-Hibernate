package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {

    private static Connection con;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/crud_db",
                        "root",
                        "763168" 
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}

