package low_level_design_patterns.BookMyShow.entites;

import low_level_design_patterns.BookMyShow.enums.SeatStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class ShowSeat {
    private String        showSeatId;
    private Seat          seat;
    private SeatStatus status;
    private String        lockedByUserId;
    private LocalDateTime lockExpiry;

    public ShowSeat(Seat seat) {
        this.showSeatId = UUID.randomUUID().toString();
        this.seat       = seat;
        this.status       = SeatStatus.AVAILABLE;
    }

    public synchronized boolean lock(String userId){

        if(status == SeatStatus.LOCKED && isLockExpired()){
            unlock();
        }

        if(status != SeatStatus.AVAILABLE){
            return false;
        }

        status = SeatStatus.LOCKED;
        lockedByUserId = userId;
        lockExpiry = LocalDateTime.now().plusMinutes(10);

        return true;
    }

    public synchronized void unlock(){

    }

    public  boolean isLockExpired(){
        return false;
    }

}
