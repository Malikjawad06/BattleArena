package BattleArena;

// Arv: Archer ärver egenskaper och metoder från GameCharacter.
public class Archer extends GameCharacter {

    public Archer(String name) {
        super(name, 100, 18);
    }

    // Polymorfism: Archer har en egen implementation av specialAbility().
    @Override
    public void specialAbility() {
        System.out.println(getName() + " använder Power Shot!");
        System.out.println("Archer gör en kraftfull specialattack!");
    }
}