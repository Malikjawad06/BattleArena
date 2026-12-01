package scr.main.java.BattleArena;

import java.util.Random;

public abstract class GameCharacter implements CombatAction {

    protected String name;
    protected int hp;
    protected int maxHp;
    protected int minDamage;
    protected int maxDamage;
    protected boolean defending;

    protected Random random = new Random();

    public GameCharacter(String name, int hp,
                         int minDamage, int maxDamage) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
        this.defending = false;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void attack(GameCharacter opponent) {
        int damage = random.nextInt(
                maxDamage - minDamage + 1
        ) + minDamage;

        if (opponent.defending) {
            damage = damage / 2;
            opponent.defending = false;
        }

        opponent.takeDamage(damage);

        System.out.println(name + " attackerar "
                + opponent.getName() + " och gör "
                + damage + " skada!");
    }

    public void defend() {
        defending = true;
        System.out.println(name + " försvarar sig!");
    }

    public void heal() {
        int amount = 20;

        int oldHp = hp;
        hp = Math.min(maxHp, hp + amount);

        System.out.println(name + " läker "
                + (hp - oldHp) + " HP!");
    }

    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }

    public abstract void specialAbility(GameCharacter opponent);

    public void perform(GameCharacter opponent) {
        attack(opponent);
    }

    public void showStatus() {
        System.out.println(name + " har "
                + hp + "/" + maxHp + " HP kvar.");
    }
}
