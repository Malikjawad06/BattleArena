package BattleArena;

// Basklass som Warrior, Mage och Archer ärver från.
public abstract class GameCharacter {

    private String name;
    private int hp;
    private int maxHp;
    private int attackDamage;

    public GameCharacter(String name, int hp, int attackDamage) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackDamage = attackDamage;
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

    public int getAttackDamage() {
        return attackDamage;
    }

    public void takeDamage(int damage) {
        if (damage < 0) {
            return;
        }

        setHp(hp - damage);
    }

    public void heal(int amount) {
        if (amount < 0) {
            return;
        }

        setHp(hp + amount);
    }

    private void setHp(int newHp) {
        hp = Math.max(0, Math.min(maxHp, newHp));
    }

    // Polymorfism: varje karaktärstyp implementerar sin egen specialförmåga.
    public abstract void specialAbility();
}