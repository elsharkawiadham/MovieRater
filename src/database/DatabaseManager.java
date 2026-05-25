package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseManager {

    private static final String URL =
            "jdbc:sqlite:database/movierater.db";



    public Connection connect() {

        try {

            Connection connection =
                    DriverManager.getConnection(
                            URL
                    );

            System.out.println(
                    "Database connected"
            );

            return connection;

        }

        catch (
                Exception e
        ) {

            System.out.println(
                    e.getMessage()
            );

            return null;

        }

    }



    public void createTables() {

        String userTable =

                """
                CREATE TABLE IF NOT EXISTS User (

                    UserID INTEGER PRIMARY KEY,

                    Age INTEGER,

                    Email TEXT

                );
                """;



        String movieTable =

                """
                CREATE TABLE IF NOT EXISTS Movie (

                    MovieID INTEGER PRIMARY KEY,

                    Title TEXT,

                    ReleaseYear INTEGER,

                    Director TEXT,

                    Genre TEXT

                );
                """;



        String viewingTable =

                """
                CREATE TABLE IF NOT EXISTS ViewingHabit (

                    UserID INTEGER,

                    MovieID INTEGER,

                    MinutesWatched INTEGER,

                    FOREIGN KEY(UserID)
                    REFERENCES User(UserID),

                    FOREIGN KEY(MovieID)
                    REFERENCES Movie(MovieID)

                );
                """;



        try (

                Connection connection =
                        connect();

                Statement statement =
                        connection.createStatement()

        ) {

            statement.execute(
                    userTable
            );

            statement.execute(
                    movieTable
            );

            statement.execute(
                    viewingTable
            );

            System.out.println(
                    "Tables created"
            );

        }

        catch (

                Exception e

        ) {

            System.out.println(
                    e.getMessage()
            );

        }

    }

}