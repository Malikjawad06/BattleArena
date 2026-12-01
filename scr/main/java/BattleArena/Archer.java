package scr.main.java.BattleArena;

public class Archer extends GameCharacter {

    public Archer(String name) {
        super(name, 100, 6, 16);
    }

    @Override
    public void specialAbility(GameCharacter opponent) {
        int damage = 22;

        opponent.takeDamage(damage);

        System.out.println(name
                + " använder DOUBLE SHOT och gör "
                + damage + " skada!");
    }
}

