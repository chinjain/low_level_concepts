package low_level_design_patterns.BookMyShow.entites;

import low_level_design_patterns.BookMyShow.enums.SeatType;

import java.util.UUID;

public class Seat {

    private String   seatId;
    private char     row;
    private int      number;
    private SeatType type;
    private double   price;

    public Seat(char row, int number, SeatType type) {
        this.seatId  = UUID.randomUUID().toString();
        this.row     = row;
        this.number  = number;
        this.type    = type;
        this.price   = basePriceFor(type);
    }

    private double basePriceFor(SeatType type) {
        return switch (type) {
            case SILVER -> 150.0;
            case GOLD -> 250.0;
            case PLATINUM -> 400.0;
            default -> 150.0;
        };
    }

    public String   getSeatId() { return seatId; }
    public char     getRow()    { return row; }
    public int      getNumber() { return number; }
    public SeatType getType()   { return type; }
    public double   getPrice()  { return price; }

    @Override
    public String toString() {
        return row + "" + number + "[" + type + "]";
    }

}
