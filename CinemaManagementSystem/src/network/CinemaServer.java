package network;

import java.io.*;
import java.net.*;
import service.MovieManager;
import service.BookingManager;

public class CinemaServer extends Thread {

    public static final int PORT = 5050;

    public CinemaServer() {
        setDaemon(true);
    }

    @Override
    public void run() {

        try {

            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("Cinema server started on port " + PORT);

            while (true) {

                try {

                    Socket socket = serverSocket.accept();

                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                    );

                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                    String command = in.readLine();
                    String reply;

                    if (command == null) {
                        reply = "Empty request.";
                    }
                    else if (command.equals("MOVIES")) {
                        reply = MovieManager.getMoviesText();
                    }
                    else if (command.equals("SALES")) {
                        reply = BookingManager.getSalesReportText();
                    }
                    else {
                        reply = "Unknown command.";
                    }

                    out.println(reply);
                    out.println("END");

                    in.close();
                    out.close();
                    socket.close();

                } catch (IOException e) {

                    System.out.println("Client error: " + e.getMessage());
                }
            }

        } catch (IOException e) {

            System.out.println("Server could not start: " + e.getMessage());
        }
    }
}