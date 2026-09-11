package karol.multiplayertest;

public class Lobby {

    private String code;
    private PlayerHandler playerHandler;
    private GameManager gameManager;

    public Lobby(){
        playerHandler = new PlayerHandler();
        gameManager = new GameManager(playerHandler);
    }

    public PlayerHandler getPlayerHandler(){
        return playerHandler;
    }

    public  GameManager getGameManager(){
        return gameManager;
    }

    public String getCode(){
        return code;
    }
}
