package BattleArena;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void warriorHasCorrectStartingHp() {
        Warrior warrior = new Warrior("Test");
        assertEquals(120, warrior.getHp());
    }

    @Test
    void mageCanHeal() {
        Mage mage = new Mage("Test");
        mage.takeDamage(20);
        mage.heal(20);

        assertEquals(100, mage.getHp());
    }

    @Test
    void archerTakesDamage() {
        Archer archer = new Archer("Test");
        archer.takeDamage(30);

        assertEquals(70, archer.getHp());
    }

    @Test
    void hpCannotGoBelowZero() {
        Warrior warrior = new Warrior("Test");
        warrior.takeDamage(500);

        assertEquals(0, warrior.getHp());
    }

    @Test
    void hpCannotExceedMaximum() {
        Mage mage = new Mage("Test");
        mage.heal(100);

        assertEquals(100, mage.getHp());
    }
    @Test
    void negativeDamageDoesNotIncreaseHp() {
        Warrior warrior = new Warrior("Test");

        warrior.takeDamage(-10);

        assertEquals(120, warrior.getHp());
    }
}