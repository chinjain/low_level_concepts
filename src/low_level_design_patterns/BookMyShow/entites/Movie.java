package low_level_design_patterns.BookMyShow.entites;

import java.util.UUID;

public class Movie {
    private final String movieId;
    private final String title;
    private String genre;
    private final int durationMins;
    private final String language;

    public Movie(String title, String genre,
                 int durationMins, String language) {
        this.movieId      = UUID.randomUUID().toString();
        this.title        = title;
        this.genre        = genre;
        this.durationMins = durationMins;
        this.language     = language;
    }

    public String getId()          { return movieId; }
    public String getTitle()       { return title; }
    public int    getDuration()    { return durationMins; }
}
