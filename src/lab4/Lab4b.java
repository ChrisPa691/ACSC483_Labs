package lab4;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Lab4b {
    public static void main(String[] args) {
        DBConnect database = new DBConnect();
        String query = "SELECT b.boatid, b.name AS boat_name "
                + "FROM boat b "
                + "JOIN category c ON b.fkcategoryid = c.categoryid "
                + "WHERE c.name = ? "
                + "ORDER BY b.boatid";

        try (Connection connection = database.connect();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, "Pontoon");

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    System.out.println(
                            resultSet.getInt("boatid") + "\t"
                                    + resultSet.getString("boat_name"));
                }
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
    }
}
