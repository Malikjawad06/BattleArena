package scr.main.java.BattleArena;

import java.util.Random;
import java.util.Scanner;

public class Game {

    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();

    private GameCharacter player;
    private GameCharacter computer;

    public void start() {

        System.out.println("========================");
        System.out.println("     BATTLE ARENA");
        System.out.println("========================");

        System.out.print("Skriv ditt namn: ");
        String name = scanner.nextLine();

        System.out.println("\nVälj din karaktär:");
        System.out.println("1. Warrior");
        System.out.println("2. Mage");
        System.out.println("3. Archer");

        int choice = readChoice(1, 3);

        if (choice == 1) {
            player = new Warrior(name);
        } else if (choice == 2) {
            player = new Mage(name);
        } else {
            player = new Archer(name);
        }

        int computerChoice = random.nextInt(3);

        if (computerChoice == 0) {
            computer = new Warrior("Computer");
        } else if (computerChoice == 1) {
            computer = new Mage("Computer");
        } else {
            computer = new Archer("Computer");
        }

        System.out.println("\nDu valde "
                + player.getClass().getSimpleName());

        System.out.println("Datorn valde "
                + computer.getClass().getSimpleName());

        while (player.isAlive() && computer.isAlive()) {

            System.out.println("\n========== NY RUNDA ==========");

            player.showStatus();
            computer.showStatus();

            System.out.println("\nDin tur:");
            System.out.println("1. Attack");
            System.out.println("2. Defend");
            System.out.println("3. Heal");
            System.out.println("4. Special");

            int action = readChoice(1, 4);

            if (action == 1) {
                player.attack(computer);
            } else if (action == 2) {
                player.defend();
            } else if (action == 3) {
                player.heal();
            } else {
                player.specialAbility(computer);
            }

            if (!computer.isAlive()) {
                break;
            }

            System.out.println("\nDatorns tur:");

            int computerAction = random.nextInt(4) + 1;

            if (computerAction == 1) {
                computer.attack(player);
            } else if (computerAction == 2) {
                computer.defend();
            } else if (computerAction == 3) {
                computer.heal();
            } else {
                computer.specialAbility(player);
            }
        }

        // Matchen är slut
        System.out.println("\n========== MATCH SLUT ==========");

        String winner;

        if (player.isAlive()) {
            winner = player.getName();
            System.out.println(player.getName() + " VANN!");
        } else {
            winner = "Computer";
            System.out.println("DATORN VANN!");
        }

        player.showStatus();
        computer.showStatus();

        // Spara matchhistorik lokalt
        MatchHistory.saveMatch(
                player.getName(),
                player.getClass().getSimpleName(),
                computer.getClass().getSimpleName(),
                winner
        );

        // Skicka resultatet till servern
        String result = "Spelare: " + player.getName()
                + " | Spelarens karaktär: "
                + player.getClass().getSimpleName()
                + " | Datorns karaktär: "
                + computer.getClass().getSimpleName()
                + " | Vinnare: " + winner;

        GameClient.sendResult(result);

        // Visa tidigare matcher
        MatchHistory.showHistory();
    }

    private int readChoice(int min, int max) {

        while (true) {

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                if (choice >= min && choice <= max) {
                    return choice;
                }

                System.out.println("Välj ett nummer mellan "
                        + min + " och " + max + ".");

            } catch (NumberFormatException e) {

                System.out.println("Skriv ett giltigt nummer!");
            }
        }
    }
}
