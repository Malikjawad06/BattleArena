
package BattleArena;

import java.util.Random;
import java.util.Scanner;

public class Game {

    private GameCharacter player;
    private GameCharacter computer;
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();
    private boolean playerDefending = false;

    public Game(GameCharacter player, GameCharacter computer) {
        this.player = player;
        this.computer = computer;
    }

    public void startGame() {
        System.out.println("Spelet börjar!");

        while (player.getHp() > 0 && computer.getHp() > 0) {
            playerTurn();

            if (computer.getHp() <= 0) {
                break;
            }

            computerTurn();
        }

        String result;

        if (player.getHp() <= 0) {
            result = computer.getName() + " vann!";
        } else {
            result = player.getName() + " vann!";
        }

        System.out.println("\n" + result);

        GameServer server = new GameServer();
        GameClient client = new GameClient(server);

        client.sendResult(result);

        System.out.println("\nTidigare matchresultat:");
        server.showHistory();
    }

    private void playerTurn() {
        int choice = 0;

        while (choice < 1 || choice > 4) {
            System.out.println("\nDin tur!");
            System.out.println("1. Attack");
            System.out.println("2. Heal");
            System.out.println("3. Defend");
            System.out.println("4. Special");
            System.out.print("Välj ett alternativ: ");

            String input = scanner.nextLine();

            try {
                choice = Integer.parseInt(input);

                if (choice < 1 || choice > 4) {
                    System.out.println("Välj en siffra mellan 1 och 4.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Felaktig inmatning! Skriv en siffra.");
            }
        }

        ActionType actionType = ActionType.values()[choice - 1];

        switch (actionType) {
            case ATTACK:
                new CombatAction(player.getAttackDamage()).perform(computer);
                System.out.println("Du attackerade!");
                System.out.println("Motståndarens HP: " + computer.getHp());
                break;

            case HEAL:
                player.heal(20);
                System.out.println("Du återställde hälsa!");
                System.out.println("Ditt HP: " + player.getHp());
                break;

            case DEFEND:
                playerDefending = true;
                System.out.println("Du försvarar dig mot nästa attack!");
                break;

            case SPECIAL:
                useSpecialAbility(player, computer);
                break;
        }
    }

    private void useSpecialAbility(GameCharacter attacker,
                                   GameCharacter target) {

        if (attacker instanceof Warrior) {
            attacker.specialAbility();
            dealDamage(target, 40);
            System.out.println("Berserker Attack gjorde 40 skada!");

        } else if (attacker instanceof Mage) {
            attacker.specialAbility();

        } else if (attacker instanceof Archer) {
            attacker.specialAbility();
            dealDamage(target, 35);
            System.out.println("Power Shot gjorde 35 skada!");
        }

        System.out.println("Motståndarens HP: " + target.getHp());
    }

    private void dealDamage(GameCharacter target, int damage) {
        if (target == player && playerDefending) {
            damage = damage / 2;
            playerDefending = false;
            System.out.println("Ditt försvar minskade skadan!");
        }

        target.takeDamage(damage);
    }

    private void computerTurn() {
        System.out.println("\nDatorns tur!");

        int choice = random.nextInt(2);

        if (choice == 0) {
            dealDamage(player, computer.getAttackDamage());
            System.out.println("Datorn attackerade!");
            System.out.println("Ditt HP: " + player.getHp());

        } else {
            useSpecialAbility(computer, player);
        }
    }
}
