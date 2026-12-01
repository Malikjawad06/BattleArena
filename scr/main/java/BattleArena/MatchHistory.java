
package scr.main.java.BattleArena;

import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class MatchHistory {

    private static final String FILE_NAME = "matchhistory.txt";

    public static void saveMatch(String playerName,
                                 String playerCharacter,
                                 String computerCharacter,
                                 String winner) {

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {

            writer.write("Spelare: " + playerName + "\n");
            writer.write("Spelarens karaktär: " + playerCharacter + "\n");
            writer.write("Datorns karaktär: " + computerCharacter + "\n");
            writer.write("Vinnare: " + winner + "\n");
            writer.write("-----------------------------\n");

            System.out.println("Matchen har sparats!");

        } catch (IOException e) {
            System.out.println("Kunde inte spara matchen: " + e.getMessage());
        }
    }

    public static void showHistory() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            System.out.println("\n===== MATCHHISTORIK =====");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Ingen matchhistorik hittades ännu.");
        }
    }
}

