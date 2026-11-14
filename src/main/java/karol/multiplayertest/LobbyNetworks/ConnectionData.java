package karol.multiplayertest.LobbyNetworks;

public class ConnectionData {

    private final String playerID;
    private int playerCount;
    private boolean isOwner;

    public ConnectionData(String playerID, int playerCount, boolean isOwner) {
        this.playerID = playerID;
        this.playerCount = playerCount;
        this.isOwner = isOwner;
    }

    public int getPlayerCount() {return playerCount;}

    //JSON removes the "is" part of the getter, so variable is just "owner" in js >:(
    public boolean isOwner() {return isOwner;}

    public String getPlayerID() {return playerID;}
}