
package model;
import java.io.Serializable;


public class Seat implements Serializable{

    private int seatID;
    private int hallID;
    private String seatNumber;

    public Seat(int seatID, int hallID, String seatNumber) {
        this.seatID = seatID;
        this.hallID = hallID;
        this.seatNumber = seatNumber;
    }

    public int getSeatID() {
        return seatID;
    }

    public int getHallID() {
        return hallID;
    }

    public String getSeatNumber() {
        return seatNumber;
    }
}
