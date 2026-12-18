package services;

import config.Database;
import models.User;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    public static String register(String fullname, String username, String email, String password){
        if (fullname.isBlank()|| username.isBlank()||email.isBlank()|| password.isBlank()){
            return "EMPTY_FIELDS";
        }

        if (password.length()<8){
            return "SHORT_PASSWORD";
        }

        String checkSql = """
                SELECT username, email
                FROM members
                WHERE username = ? OR email = ?
                """;

        try(Connection connection = Database.connect();
             PreparedStatement checkStatement =
                connection.prepareStatement(checkSql)){

            checkStatement.setString(1, username.trim());
            checkStatement.setString(2,email.trim());

            try (ResultSet result = checkStatement.executeQuery()){
                while (result.next()){

                    if (result.getString("username")
                            .equalsIgnoreCase((username.trim()))){
                        return "USERNAME_EXISTS";

                    }
                    if (result.getString("email")
                            .equalsIgnoreCase(email.trim())){
                        return "EMAIL_EXISTS";
                    }
                }
            }
            String insertSql= """
                    INSERT INTO members
                    (fullname, username, email, password_hash, role)
                    VALUES (?, ?, ?, ?,'member')
                    """;
            try (PreparedStatement insertStatement =
                    connection.prepareStatement(insertSql)){
                insertStatement.setString(1, fullname.trim());
                insertStatement.setString(2, username.trim());
                insertStatement.setString(3, email.trim());
                insertStatement.setString(4, Passwords.hash(password));

                insertStatement.executeUpdate();
            }

            return "SUCCESS";

        } catch (SQLException e) {
            e.printStackTrace();
            return "ERROR";
        }
    }


    public static User login(String username, String password) {

        String sql = """
                SELECT *
                FROM members
                WHERE username = ?
                """;

        try (Connection connection = Database.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username.trim());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    String storedHash = result.getString("password_hash");

                    if (Passwords.verify(password, storedHash)) {

                        return new User(
                                result.getInt("id"),
                                result.getString("fullname"),
                                result.getString("username"),
                                result.getString("email"),
                                result.getString("role")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}

