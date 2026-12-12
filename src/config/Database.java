package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import java.sql.Connection;

public class Database {
    private static final String URL= "jdbc:sqlite:photo_club.db";

    public static Connection connect() throws SQLException{
        return DriverManager.getConnection(URL);
    }

    public static void initialize(){


        String sql= """
                
                CREATE TABLE IF NOT EXISTS members(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                fullname TEXT NOT NULL,
                username TEXT NOT NULL UNIQUE,
                email TEXT NOT NULL UNIQUE,
                password_hash TEXT NOT NULL,
                role TEXT NOT NULL DEFAULT 'member'
                );
                
                """;

        try (Connection connection = connect();
             Statement statement= connection.createStatement()){

            statement.executeUpdate(sql);

            System.out.println("Database initialized successfully!");

        }catch (SQLException e){
            System.out.println("Error" + e.getMessage());
        }

    }
}
