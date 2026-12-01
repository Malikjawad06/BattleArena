package scr.main.java.BattleArena;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class GameServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        System.out.println("Battle Arena Server startar...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server väntar på klient...");

            while (true) {

                try (Socket socket = serverSocket.accept();
                     BufferedReader reader = new BufferedReader(
                             new InputStreamReader(socket.getInputStream()))) {

                    String result = reader.readLine();

                    if (result != null) {

                        System.out.println("Resultat mottaget:");
                        System.out.println(result);

                        try (FileWriter writer =
                                     new FileWriter("serverhistory.txt", true)) {

                            writer.write(result + System.lineSeparator());
                        }

                        System.out.println("Resultatet har sparats på servern!");
                    }

                } catch (IOException e) {
                    System.out.println("Fel vid klientanslutning: "
                            + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Serverfel: " + e.getMessage());
        }
    }
}
