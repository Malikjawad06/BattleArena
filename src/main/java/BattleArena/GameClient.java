package BattleArena;

public class GameClient {

    private GameServer server;

    public GameClient(GameServer server) {
        this.server = server;
    }

    public void sendResult(String result) {
        server.saveResult(result);
    }
}