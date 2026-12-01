package BattleArena;

// Arv: Mage ärver egenskaper och metoder från GameCharacter.
public class Mage extends GameCharacter {

    public Mage(String name) {
        super(name, 100, 15);
    }

    // Polymorfism: Mage har en egen implementation av specialAbility().
    @Override
    public void specialAbility() {
        heal(30);
        System.out.println(getName() + " använder Magic Heal!");
        System.out.println("Mage återställer 30 HP!");
    }
}