import java.util.Scanner;

import database.DatabaseManager;
import service.MovieRaterService;

public class Main {

    public static void main(String[] args) {

        DatabaseManager db =
                new DatabaseManager();

        db.createTables();



        MovieRaterService service =
                new MovieRaterService();



        service.importCSV();



        Scanner input =
                new Scanner(
                        System.in
                );



        boolean running =
                true;



        while (running) {

            try {

                System.out.println();

                System.out.println(
                        "===== MOVIERATER ====="
                );

                System.out.println(
                        "1 Add User"
                );

                System.out.println(
                        "2 Show Viewing Habits"
                );

                System.out.println(
                        "3 Change Movie Title"
                );

                System.out.println(
                        "4 Delete Viewing Habit"
                );

                System.out.println(
                        "5 Mean Age"
                );

                System.out.println(
                        "6 Users Watching Movie"
                );

                System.out.println(
                        "7 Total Minutes Watched"
                );

                System.out.println(
                        "8 Users Watching More Than One Movie"
                );

                System.out.println(
                        "9 Add Email Column"
                );

                System.out.println(
                        "0 Exit"
                );



                int choice =

                        Integer.parseInt(
                                input.nextLine()
                        );



                switch (choice) {



                    case 1:

                        System.out.print(
                                "User ID: "
                        );

                        int uid =
                                Integer.parseInt(
                                        input.nextLine()
                                );



                        System.out.print(
                                "Age: "
                        );

                        int age =
                                Integer.parseInt(
                                        input.nextLine()
                                );



                        System.out.print(
                                "Email: "
                        );

                        String email =
                                input.nextLine();



                        service.addUser(
                                uid,
                                age,
                                email
                        );

                        break;



                    case 2:

                        System.out.print(
                                "User ID: "
                        );

                        service.showViewingHabits(

                                Integer.parseInt(
                                        input.nextLine()
                                )

                        );

                        break;



                    case 3:

                        System.out.print(
                                "Movie ID: "
                        );

                        int movieID =
                                Integer.parseInt(
                                        input.nextLine()
                                );



                        System.out.print(
                                "New Title: "
                        );

                        String title =
                                input.nextLine();



                        service.updateMovieTitle(

                                movieID,

                                title

                        );

                        break;



                    case 4:

                        System.out.print(
                                "User ID: "
                        );

                        int user =
                                Integer.parseInt(
                                        input.nextLine()
                                );



                        System.out.print(
                                "Movie ID: "
                        );

                        int movie =
                                Integer.parseInt(
                                        input.nextLine()
                                );



                        service.deleteViewingHabit(

                                user,

                                movie

                        );

                        break;



                    case 5:

                        service.meanAge();

                        break;



                    case 6:

                        System.out.print(
                                "Movie ID: "
                        );

                        service.usersWatchingMovie(

                                Integer.parseInt(
                                        input.nextLine()
                                )

                        );

                        break;



                    case 7:

                        service.totalMinutesWatched();

                        break;



                    case 8:

                        service.usersWatchingMultipleMovies();

                        break;



                    case 9:

                        service.addEmailColumn();

                        break;



                    case 0:

                        running =
                                false;

                        break;



                    default:

                        System.out.println(
                                "Invalid option"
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



        input.close();



        System.out.println(
                "Program closed"
        );

    }

}