package karol.multiplayertest;

public class ConnectionData {
    private int playerCount;
    private boolean isOwner;

    public ConnectionData(int playerCount, boolean isOwner) {
        this.playerCount = playerCount;
        this.isOwner = isOwner;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    //JSON removes the "is" part of the getter, so variable is just "owner" in js >:(
    public boolean isOwner() {
        return isOwner;
    }
}