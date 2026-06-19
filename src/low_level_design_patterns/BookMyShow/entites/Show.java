package low_level_design_patterns.BookMyShow.entites;

import low_level_design_patterns.BookMyShow.enums.SeatStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class Show {

    private Movie movie;
    private LocalDate showDate;
    private LocalTime showTime;

    Map<Integer, SeatStatus> seatStatusMap = new HashMap<>();
    private final Map<Integer, ReentrantLock> seatLocks = new HashMap<>();

    public Show(Movie movie, Screen screen, LocalDate date, LocalTime time){
        this.movie = movie;
        this.showDate = date;
        this.showTime = time;

        for(Seat seat : screen.getSeats()){
            seatStatusMap.put(seat.getNumber(),SeatStatus.AVAILABLE);
            seatLocks.put(seat.getNumber(), new ReentrantLock());
        }
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public LocalTime getShowTime() {
        return showTime;
    }

    public boolean lockSeats(List<Integer> seatIds){
        List<Integer> sorted = new ArrayList<>(seatIds);

        Collections.sort(sorted);

        List<ReentrantLock> acquiredLocks = new ArrayList<>();
        try{
            for(int seatId : sorted){
                ReentrantLock lock = seatLocks.get(seatId);
                lock.lock();
                acquiredLocks.add(lock);
            }

            for(int seatId : sorted){

                if(seatStatusMap.get(seatId) != SeatStatus.AVAILABLE){
                    return false;
                }
            }

            for (int seatId : sorted) {
                seatStatusMap.put(seatId, SeatStatus.LOCKED);
            }
            return true;
        } finally {
            for(ReentrantLock lock : acquiredLocks){
                lock.unlock();
            }
        }
    }
}
