
package model;
import java.io.Serializable;
import java.util.ArrayList;

public class Hall implements Serializable{

    private int hallID;
    private String hallName;
    private ArrayList<Seat> seats;

    public Hall(int hallID, String hallName) {
        this.hallID = hallID;
        this.hallName = hallName;
        seats = new ArrayList<Seat>();
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public void removeSeat(int seatID) {

        for (int i = 0; i < seats.size(); i++) {

            if (seats.get(i).getSeatID() == seatID) {
                seats.remove(i);
                break;
            }
        }
    }

    public void displaySeats() {

        for (int i = 0; i < seats.size(); i++) {
            System.out.println(seats.get(i).getSeatNumber());
        }
    }

    public int getHallID() {
        return hallID;
    }

    public String getHallName() {
        return hallName;
    }

    public ArrayList<Seat> getSeats() {
        return seats;
    }
}
