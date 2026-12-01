package BattleArena;

// Arv: Warrior ärver egenskaper och metoder från GameCharacter.
public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name, 120, 20);
    }

    // Polymorfism: Warrior har en egen implementation av specialAbility().
    @Override
    public void specialAbility() {
        System.out.println(getName() + " använder Berserker Attack!");
        System.out.println("Warrior gör en kraftfull specialattack!");
    }
}