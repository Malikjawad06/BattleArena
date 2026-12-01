package BattleArena;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class GameServer {

    private static final Path FILE_NAME = Path.of("matchhistory.txt");

    public void saveResult(String result) {
        try {
            Files.writeString(
                    FILE_NAME,
                    result + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("Matchresultatet har sparats!");

        } catch (IOException e) {
            System.out.println("Kunde inte spara matchresultatet.");
        }
    }

    public void showHistory() {
        try {
            if (!Files.exists(FILE_NAME)) {
                System.out.println("Ingen matchhistorik hittades.");
                return;
            }

            List<String> results = Files.readAllLines(FILE_NAME);

            System.out.println("\n--- Matchhistorik ---");

            for (String result : results) {
                System.out.println(result);
            }

        } catch (IOException e) {
            System.out.println("Kunde inte läsa matchhistoriken.");
        }
    }
}