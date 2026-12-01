
package scr.main.java.BattleArena;

public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name, 120, 5, 15);
    }

    @Override
    public void specialAbility(GameCharacter opponent) {
        int damage = 25;

        opponent.takeDamage(damage);

        System.out.println(name
                + " använder POWER STRIKE och gör "
                + damage + " skada!");
    }
}
