package LibraryManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.DatabaseMetaData;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/lms_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = "Bhanutej"; 

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found!", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✅ Connection established successfully!");
                System.out.println("Database name: " + conn.getCatalog());

                DatabaseMetaData metaData = conn.getMetaData();
                try (ResultSet tables = metaData.getTables(conn.getCatalog(), null, "%", new String[] {"TABLE"})) {
                    System.out.println("Tables in the database:");
                    boolean found = false;
                    while (tables.next()) {
                        System.out.println(" - " + tables.getString("TABLE_NAME"));
                        found = true;
                    }
                    if (!found) {
                        System.out.println(" (No tables found — check if you created them in lms_db)");
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error connecting to the database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
