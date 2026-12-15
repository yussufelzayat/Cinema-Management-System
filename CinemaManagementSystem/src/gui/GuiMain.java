package gui;

import app.Main;
import network.CinemaServer;

public class GuiMain {

    public static void main(String[] args) {

        Main.loadAllData();

        CinemaServer server = new CinemaServer();
        server.start();

        LoginFrame login = new LoginFrame();
        login.setVisible(true);
    }
}
