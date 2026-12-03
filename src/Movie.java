public class Movie
{
    public static enum GENRE{
        ACTION,
        COMEDY,
        THRILLER,
        UNKNOWN
    }
    private String title;
    private final int  id;
    private int duration;
    private GENRE Genre;
    private static int nextId = 1;

    public String getTitle() {
        return title;
    }


    public int getId() {
        return id;
    }

    public GENRE getGenre() {
        return Genre;
    }

    public Movie(String title, int duration, GENRE genre) {
        this.title = title;
        if(duration > 0)
        {
            this.duration = duration;
        }
        else
        {
            this.duration = 90;
        }
        Genre = genre;
        this.id = nextId++;
    }

    public Movie(String title, int duration) {
        this.title = title;
        if(duration > 0)
        {
            this.duration = duration;
        }
        else
        {
            this.duration = 90;
        }
        this.Genre = GENRE.UNKNOWN;
        this.id = nextId++;
    }

    public int getDuration()
    {
        return duration;
    }

    public void setDuration(int duration)
    {
        if(duration<=0)
        {
            System.out.println("Negative or duration 0 is invalid");
            return;
        }
        this.duration = duration;
    }

    @Override
    public String toString() {
        return
                "title='" + title + '\'' +
                ", id=" + id +
                ", duration=" + duration +
                ", Genre=" + Genre +
                '}';
    }
}
