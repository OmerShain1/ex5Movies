//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();
        cinema.addMovie(new Movie("Green mile", 146, Movie.GENRE.THRILLER));
        cinema.addMovie(new Movie("Toy Story", 120));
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



    }
}
