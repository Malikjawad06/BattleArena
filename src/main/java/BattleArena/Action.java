package BattleArena;

// Interface: definierar en gemensam metod som olika klasser kan implementera.
public interface Action {
    void perform(GameCharacter target);
}