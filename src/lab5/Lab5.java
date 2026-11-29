package lab5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import lab4.DBConnect;

public class Lab5 {
    private static final String CREATE_TABLE_SQL =
            "CREATE TABLE IF NOT EXISTS boat_rating ("
                    + "ratingid INT NOT NULL PRIMARY KEY, "
                    + "fkcustomerid INT NOT NULL, "
                    + "fkboatid INT NOT NULL, "
                    + "rating INT NOT NULL, "
                    + "`comment` VARCHAR(150) NOT NULL, "
                    + "CONSTRAINT fk_boat_rating_customer "
                    + "FOREIGN KEY (fkcustomerid) REFERENCES customer(customerid), "
                    + "CONSTRAINT fk_boat_rating_boat "
                    + "FOREIGN KEY (fkboatid) REFERENCES boat(boatid), "
                    + "CONSTRAINT chk_boat_rating_stars CHECK (rating BETWEEN 1 AND 5)"
                    + ")";

    private static final String INSERT_SQL =
            "INSERT INTO boat_rating "
                    + "(ratingid, fkcustomerid, fkboatid, rating, `comment`) "
                    + "VALUES (?, ?, ?, ?, ?)";

    private static final int[][] RATINGS = {
        {1, 381, 32, 3},
        {2, 151, 25, 4},
        {3, 476, 26, 5},
        {4, 94, 54, 5},
        {5, 488, 48, 1}
    };

    private static final String[] COMMENTS = {
        "Small for a group of 20",
        "Not fast enough for a water craft",
        "A ship full of adventure!",
        "Miami Vice can't keep up!",
        "Had to be rescued 5m from shore "
    };

    public static void main(String[] args) throws SQLException {
        DBConnect database = new DBConnect();

        try (Connection connection = database.connect();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(CREATE_TABLE_SQL);
            connection.setAutoCommit(false);

            try (PreparedStatement insert = connection.prepareStatement(INSERT_SQL)) {
                for (int i = 0; i < RATINGS.length; i++) {
                    insert.setInt(1, RATINGS[i][0]);
                    insert.setInt(2, RATINGS[i][1]);
                    insert.setInt(3, RATINGS[i][2]);
                    insert.setInt(4, RATINGS[i][3]);
                    insert.setString(5, COMMENTS[i]);
                    insert.addBatch();
                }

                int[] results = insert.executeBatch();
                connection.commit();
                System.out.println("Inserted " + results.length + " boat ratings.");
            } catch (SQLException exception) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackException) {
                    exception.addSuppressed(rollbackException);
                }
                throw exception;
            }
        }
    }
}
