package lab4;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Lab4 {
    public static void main(String[] args) {
        DBConnect database = new DBConnect();

        try (Connection connection = database.connect();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(
                     "SELECT boatid, name, fkcolourid, hour_rate, daily_rate "
                             + "FROM boat")) {

            while (resultSet.next()) {
                int boatId = resultSet.getInt("boatid");
                String name = resultSet.getString("name");
                int colourId = resultSet.getInt("fkcolourid");
                double hourRate = resultSet.getDouble("hour_rate");
                double dailyRate = resultSet.getDouble("daily_rate");

                System.out.println(boatId + "\t" + name + "\t" + colourId
                        + "\t" + hourRate + "\t" + dailyRate);
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
    }
}
