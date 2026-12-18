package services;

import config.Database;
import models.User;

import javax.print.attribute.DocAttribute;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MemberService {

    public static List<User>getAllMembers() throws SQLException{
        List<User> members = new ArrayList<>();

        String sql = """
                SELECT id , fullname, username, email, role
                FROM members
                ORDER BY fullname""";

        try(Connection connection = Database.connect();
            PreparedStatement statement= connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()){

            while(result.next()) {
                User user = new User(
                        result.getInt("id"),
                        result.getString("fullname"),
                        result.getString("username"),
                        result.getString("email"),
                        result.getString("role")
                );
                members.add(user);
            }
        }
        return members;
    }
}
