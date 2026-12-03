public class Cinema
{
    private Movie[] movies = new Movie[10];
    private int logicSize = 0;
    private Screening[] screenings = new Screening[20];
    private int screeningsLogicSize = 0;

    public void addMovie(Movie movie)
    {
        if(movie==null)
        {
            System.out.println("Movie cannot be null");
            return;
        }
        if(logicSize == movies.length)
        {
            doubleLength();
        }
        movies[logicSize++] = movie;

    }

    private void doubleLength()
    {
        Movie[] temp = new Movie[movies.length*2];
        for (int i = 0; i < logicSize; i++)
        {
            temp[i] = movies[i];
        }
        movies = temp;
    }

    public Movie findMovie(String title)
    {
        for (Movie movie : movies)
        {
            if(movie == null)
                continue;
            if(movie.getTitle().equalsIgnoreCase(title)){
                return movie;
            }
        }
        return null;
    }

    public void printMovies()
    {
        for (int i = 0; i < logicSize; i++)
        {
            System.out.println(movies[i].toString());
        }
    }

    public void printMovies(Movie.GENRE genre)
    {
        for (int i = 0; i < logicSize; i++)
        {
            if(movies[i].getGenre() != genre){
                continue;
            }
            System.out.println(movies[i].toString());
        }

    }

    public double getAverageDuration()
    {
        int sum = 0;
        for (int i = 0; i < logicSize; i++)
        {
            sum += movies[i].getDuration();
        }
        return (double)sum/logicSize;
    }

    public boolean addScreening(Screening screening)
    {
        if(screening == null)
        {
            System.out.println("Screening can't be null");
            return false;
        }
        if(screeningsLogicSize >= screenings.length)
        {
            System.out.println("No space available for screening");
            return false;
        }
        screenings[logicSize++] = screening;
        return true;
    }

    public Screening findScreening(int id)
    {
        for (Screening screening : screenings) {
            if(screening == null)
                continue;
            if(screening.getId() == id)
                return screening;
        }
        return null;
    }

    public void printScreenings()
    {
        for (Screening screening : screenings) {
            if(screening == null)
                continue;
            System.out.println(screening.toString());

        }
    }

    public void printScreenings(Movie movie)
    {
        if(movie == null){
            System.out.println("Movie can't be null");
            return;
        }
        for (Screening screening : screenings) {
            if(screening == null)
                continue;
            if(screening.getMovie() == movie)
                System.out.println(screening.toString());

        }
    }

    public boolean removeMovie(int id)
    {
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] == null) {
                continue;
            }
            if (movies[i].getId() == id) {
                movies[i] = null;
                return true;
            }
        }
        return false;
    }
}
