public class Cinema
{
    private Movie[] movies = new Movie[10];
    private int logicSize = 0;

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
}
