package low_level_design_patterns.BookMyShow.entites;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Screen {

    private String screenId;
    private int        screenNumber;
    private List<Seat> seats;
    private final Map<LocalDate, List<Show>> showsByDate = new HashMap<>();

    public Screen(int screenNumber) {
        this.screenId     = UUID.randomUUID().toString();
        this.screenNumber = screenNumber;
        this.seats        = new ArrayList<>();
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public String     getScreenId()    { return screenId; }
    public List<Seat> getSeats()       { return seats; }

//    public static Screen buildScreen(
//            int number, int silverRows,
//            int goldRows, int platRows) {
//
//    }


}
