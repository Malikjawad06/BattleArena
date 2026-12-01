
package scr.main.java.BattleArena;

public class Mage extends GameCharacter {

    public Mage(String name) {
        super(name, 90, 8, 18);
    }

    @Override
    public void specialAbility(GameCharacter opponent) {
        int damage = 30;

        opponent.takeDamage(damage);

        System.out.println(name
                + " använder FIREBALL och gör "
                + damage + " skada!");
    }
}
