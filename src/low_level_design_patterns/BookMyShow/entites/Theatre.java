package low_level_design_patterns.BookMyShow.entites;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Theatre {
    private String       theatreId;
    private String       name;
    private String       city;
    private List<Screen> screens;

    public Theatre(String name, String city) {
        this.theatreId = UUID.randomUUID().toString();
        this.name      = name;
        this.city      = city;
        this.screens   = new ArrayList<>();
    }

    public void         addScreen(Screen s) { screens.add(s); }
    public String       getTheatreId()      { return theatreId; }
    public String       getName()           { return name; }
    public String       getCity()           { return city; }
    public List<Screen> getScreens()        { return screens; }

}
