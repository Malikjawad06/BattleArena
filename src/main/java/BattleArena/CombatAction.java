package BattleArena;

public class CombatAction implements Action {

    private int damage;

    public CombatAction(int damage) {
        this.damage = damage;
    }

    @Override
    public void perform(GameCharacter target) {
        target.takeDamage(damage);

        System.out.println(target.getName()
                + " får " + damage + " skada!");

        System.out.println("HP kvar: " + target.getHp());
    }
}