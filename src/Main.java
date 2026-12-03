//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();
        cinema.addMovie(new Movie("Green mile", 146, Movie.GENRE.THRILLER));
        Movie m2 = new Movie("Toy Story", 120);
        cinema.addMovie(m2);
        cinema.addMovie(new Movie("John wick", 200, Movie.GENRE.ACTION));
        Movie m1 = new Movie("HaMossad", 150, Movie.GENRE.COMEDY);
        cinema.addMovie(m1);

        cinema.printMovies();

        System.out.println("\nAction Movies: ");
        cinema.printMovies(Movie.GENRE.ACTION);
        System.out.println("\nAverage duration: ");
        System.out.println(cinema.getAverageDuration());
        System.out.println();

        if (cinema.findMovie("Toy Story") != null) {
            cinema.findMovie("Toy Story").setDuration(170);
            System.out.println(cinema.findMovie("Toy Story").toString());
            System.out.println();
        }


        cinema.findMovie("Green mile").setDuration(-5);
        System.out.println(cinema.findMovie("Green mile").toString());
        System.out.println();

        m1.setDuration(22);
        System.out.println(cinema.findMovie("HaMossad").toString());

        //changing the original variable changed the value of it in the Cinema movie array,
        //this happens because the array stores pointers, the same ones as the original variables,
        //and because they point to the same place in memory, changing one affects the other.


        //7.
        System.out.println("Screenings: \n\n");
        Screening s1 = new Screening(m2, "19:00");
        Screening s2 = new Screening(m2, "14:00", 5);
        Screening s3 = new Screening(m1, "15:30");
        cinema.addScreening(s1);
        cinema.addScreening(s2);
        cinema.addScreening(s3);

        s1.reserveSeat(1);
        s1.reserveSeat(1);//failed
        s2.reserveSeat(1);//works

        s1.reserveSeat(0);//failed
        s1.cancelReservation(1);
        s1.cancelReservation(1);//failed
        System.out.println("Available seats: " + s1.getAvailableSeats());

        System.out.println(cinema.findScreening(s1.getId()).toString());
        System.out.println("seats: \n" + cinema.findScreening(s1.getId()).getAvailableSeats());

        s1.getMovie().setDuration(15);
        System.out.println(s2.getMovie().getDuration());
        System.out.println(cinema.findMovie("Toy Story").getDuration());//updates both movie in array and the screening

        cinema.removeMovie(m2.getId());

        if(cinema.findMovie("toy Story")==null){
            System.out.println("movie not found");
        }

        if(s1.getMovie() != null){
            System.out.println("movie found");
        }

        /*8 - Questions
        each screening has a reference (pointer) to a movie object,
        and because multiple screenings can have pointers to the same movie, multiple screening can have the same movie

        each screening has an array of Seat type. each screening has a different array
        of seat objects. this is why changing one screening's seat array does not affect
        other screening objects.

         after removing a movie from the array, the cinema object does not have a pointer
         to that movie, but the movie can still have pointes (from screenings or movie objects).
         so removing it from the array does not necessarily make it set to be deleted.

         a static field can be changed, and it's a class field, which means it doesn't exist
         for every instance. the final id field is different for every instance of the class,
         and is a constant value, meaning it cannot be changed at all.



         */
    }
}
