package org.example;

import BattleArena.Game;
import BattleArena.Warrior;
import BattleArena.Mage;

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("      WELCOME TO BATTLE ARENA");
        System.out.println("==============================");

        Warrior player = new Warrior("Player");
        Mage computer = new Mage("Computer");

        Game game = new Game(player, computer);

        game.startGame();
    }
}