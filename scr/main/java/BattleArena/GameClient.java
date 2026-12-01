package scr.main.java.BattleArena;

import java.io.PrintWriter;
import java.io.IOException;
import java.net.Socket;

public class GameClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void sendResult(String result) {

        try (Socket socket = new Socket(HOST, PORT);
             PrintWriter writer = new PrintWriter(
                     socket.getOutputStream(), true)) {

            writer.println(result);

            System.out.println("Resultatet skickades till servern!");

        } catch (IOException e) {
            System.out.println("Kunde inte kontakta servern: "
                    + e.getMessage());
        }
    }
}
