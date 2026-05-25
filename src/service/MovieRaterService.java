package service;

import database.DatabaseManager;

import java.io.BufferedReader;
import java.io.FileReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MovieRaterService {

    DatabaseManager db =
            new DatabaseManager();



    public void importCSV() {

        String file =
                "dataset/movie_habits.csv";

        try (

                Connection connection =
                        db.connect();

                BufferedReader reader =
                        new BufferedReader(
                                new FileReader(file)
                        )

        ) {

            reader.readLine();

            String line;

            while (

                    (line =
                            reader.readLine())

                            !=

                            null

            ) {

                String[] data =
                        line.split(",");

                int userID =
                        Integer.parseInt(data[0]);

                int age =
                        Integer.parseInt(data[1]);

                int movieID =
                        Integer.parseInt(data[2]);

                String title =
                        data[3];

                int year =
                        Integer.parseInt(data[4]);

                String director =
                        data[5];

                String genre =
                        data[6];

                int minutes =
                        Integer.parseInt(data[7]);



                PreparedStatement user =

                        connection.prepareStatement(

                                """
                                INSERT OR IGNORE
                                INTO User
                                VALUES (?, ?, NULL)
                                """

                        );

                user.setInt(1, userID);
                user.setInt(2, age);

                user.execute();



                PreparedStatement movie =

                        connection.prepareStatement(

                                """
                                INSERT OR IGNORE
                                INTO Movie
                                VALUES (?, ?, ?, ?, ?)
                                """

                        );

                movie.setInt(1, movieID);

                movie.setString(2, title);

                movie.setInt(3, year);

                movie.setString(4, director);

                movie.setString(5, genre);

                movie.execute();



                PreparedStatement viewing =

                        connection.prepareStatement(

                                """
                                INSERT INTO ViewingHabit
                                VALUES (?, ?, ?)
                                """

                        );

                viewing.setInt(1, userID);

                viewing.setInt(2, movieID);

                viewing.setInt(3, minutes);

                viewing.execute();

            }

            System.out.println(
                    "CSV imported"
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



    public void addUser(
            int id,
            int age,
            String email
    ) {

        try (

                Connection c =
                        db.connect();

                PreparedStatement s =

                        c.prepareStatement(

                                """
                                INSERT INTO User
                                VALUES (?, ?, ?)
                                """

                        )

        ) {

            s.setInt(1, id);

            s.setInt(2, age);

            s.setString(3, email);

            s.execute();

            System.out.println(
                    "User added"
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



    public void showViewingHabits(
            int userID
    ) {

        try (

                Connection c =
                        db.connect();

                PreparedStatement s =

                        c.prepareStatement(

                                """
                                SELECT
                                Title,
                                MinutesWatched

                                FROM ViewingHabit

                                JOIN Movie

                                ON

                                ViewingHabit.MovieID
                                =
                                Movie.MovieID

                                WHERE UserID = ?
                                """

                        )

        ) {

            s.setInt(
                    1,
                    userID
            );

            ResultSet r =
                    s.executeQuery();

            while (

                    r.next()

            ) {

                System.out.println(

                        r.getString(
                                1
                        )

                                +

                                " → "

                                +

                                r.getInt(
                                        2
                                )

                                +

                                " min"

                );

            }

        }

        catch (

                Exception e

        ) {

            System.out.println(
                    e.getMessage()
            );

        }

    }



    public void updateMovieTitle(
            int id,
            String title
    ) {

        execute(

                """
                UPDATE Movie
                SET Title=?
                WHERE MovieID=?
                """,

                title,

                id

        );

    }



    public void deleteViewingHabit(
            int user,
            int movie
    ) {

        execute(

                """
                DELETE
                FROM ViewingHabit

                WHERE UserID=?
                AND MovieID=?
                """,

                user,

                movie

        );

    }



    public void meanAge() {

        single(

                """
                SELECT AVG(Age)
                FROM User
                """,

                "Mean age"

        );

    }



    public void usersWatchingMovie(
            int movie
    ) {

        single(

                """
                SELECT COUNT(DISTINCT UserID)

                FROM ViewingHabit

                WHERE MovieID=?
                """,

                movie,

                "Users"

        );

    }



    public void totalMinutesWatched() {

        single(

                """
                SELECT SUM(MinutesWatched)

                FROM ViewingHabit
                """,

                "Minutes"

        );

    }



    public void usersWatchingMultipleMovies() {

        single(

                """
                SELECT COUNT(*)

                FROM (

                SELECT UserID

                FROM ViewingHabit

                GROUP BY UserID

                HAVING COUNT(*) > 1

                )
                """,

                "Users"

        );

    }



public void addEmailColumn() {

    try (

            Connection c =
                    db.connect();

            PreparedStatement s =

                    c.prepareStatement(

                            """
                            ALTER TABLE User
                            ADD COLUMN Email TEXT
                            """

                    )

    ) {

        s.execute();

        System.out.println(
                "Email column added"
        );

    }

    catch (

            Exception e

    ) {

        if (

                e.getMessage()
                        .contains(
                                "duplicate column"
                        )

        ) {

            System.out.println(
                    "Email column already exists"
            );

        }

        else {

            System.out.println(
                    e.getMessage()
            );

        }

    }

}



    private void execute(
            String sql,
            Object value,
            int id
    ) {

        try (

                Connection c =
                        db.connect();

                PreparedStatement s =
                        c.prepareStatement(
                                sql
                        )

        ) {

            s.setObject(
                    1,
                    value
            );

            s.setInt(
                    2,
                    id
            );

            s.executeUpdate();

            System.out.println(
                    "Completed"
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



    private void execute(
            String sql,
            int a,
            int b
    ) {

        try (

                Connection c =
                        db.connect();

                PreparedStatement s =
                        c.prepareStatement(
                                sql
                        )

        ) {

            s.setInt(
                    1,
                    a
            );

            s.setInt(
                    2,
                    b
            );

            s.executeUpdate();

            System.out.println(
                    "Completed"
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



    private void single(
            String sql,
            String label
    ) {

        try (

                Connection c =
                        db.connect();

                PreparedStatement s =
                        c.prepareStatement(
                                sql
                        )

        ) {

            ResultSet r =
                    s.executeQuery();

            if (
                    r.next()
            ) {

                System.out.println(

                        label
                                +
                                ": "
                                +
                                r.getObject(1)

                );

            }

        }

        catch (

                Exception e

        ) {

            System.out.println(
                    e.getMessage()
            );

        }

    }



    private void single(
            String sql,
            int value,
            String label
    ) {

        try (

                Connection c =
                        db.connect();

                PreparedStatement s =
                        c.prepareStatement(
                                sql
                        )

        ) {

            s.setInt(
                    1,
                    value
            );

            ResultSet r =
                    s.executeQuery();

            if (
                    r.next()
            ) {

                System.out.println(

                        label
                                +
                                ": "
                                +
                                r.getInt(1)

                );

            }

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