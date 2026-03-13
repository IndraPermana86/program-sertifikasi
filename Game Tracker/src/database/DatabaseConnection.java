package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseConnection {

    public static Connection connect() {

        Connection conn = null;

        try {

            Class.forName("org.sqlite.JDBC");

            String url = "jdbc:sqlite:gametracker.db";

            conn = DriverManager.getConnection(url);

            System.out.println("Database berhasil terhubung");

            Statement stmt = conn.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS game (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nama TEXT," +
                    "genre TEXT," +
                    "progress INTEGER)";

            stmt.execute(sql);

        } catch (Exception e) {

            System.out.println("Koneksi database gagal");
            e.printStackTrace();

        }

        return conn;
    }
}