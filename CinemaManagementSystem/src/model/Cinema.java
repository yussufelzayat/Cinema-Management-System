package model;

import java.util.ArrayList;
import java.io.Serializable;


public class Cinema implements Serializable{

    private static int cinemaCount = 0;
    private int cinemaID;
    private String name;
    private ArrayList<Hall> halls;

    public Cinema(int cinemaID, String name) {
        this.cinemaID = cinemaID;
        this.name = name;
        halls = new ArrayList<Hall>();
        cinemaCount++;
    }

    public void addHall(Hall hall) {
        halls.add(hall);
    }

    public void removeHall(int hallID) {

        for (int i = 0; i < halls.size(); i++) {

            if (halls.get(i).getHallID() == hallID) {
                halls.remove(i);
                break;
            }
        }
    }

    public int getCinemaID() {
        return cinemaID;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Hall> getHalls() {
        return halls;
    }

}


