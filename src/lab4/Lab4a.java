package lab4;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Lab4a {
    public static void main(String[] args) {
        DBConnect database = new DBConnect();
        String query = "SELECT b.boatid, b.name AS boat_name, c.name AS boat_colour "
                + "FROM boat b "
                + "JOIN boat_colour c ON b.fkcolourid = c.colourid "
                + "WHERE c.name IN (?, ?) "
                + "ORDER BY b.boatid";

        try (Connection connection = database.connect();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, "royal blue");
            statement.setString(2, "red");

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    System.out.println(
                            resultSet.getInt("boatid") + "\t"
                                    + resultSet.getString("boat_name") + "\t"
                                    + resultSet.getString("boat_colour"));
                }
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
    }
}
