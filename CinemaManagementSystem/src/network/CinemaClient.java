package network;

import java.io.*;
import java.net.*;

public class CinemaClient {

    public static String send(String command) throws IOException {

        Socket socket = new Socket("localhost", CinemaServer.PORT);
        socket.setSoTimeout(3000);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        out.println(command);

        String reply = "";
        String line = in.readLine();

        while (line != null && !line.equals("END")) {
            reply += line + "\n";
            line = in.readLine();
        }

        socket.close();

        return reply;
    }
}