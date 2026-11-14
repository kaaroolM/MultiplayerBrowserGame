package karol.multiplayertest.LobbyNetworks;

import karol.multiplayertest.Core.Vector2;

import java.util.ArrayList;

public class InputData {
    private ArrayList<Boolean> wasdKeys;
    private Vector2 mouseDirection;

    public InputData() {}

    public ArrayList<Boolean> getWasdKeys() {
        return wasdKeys;
    }

    public Vector2 getMouseDirection() {
        return mouseDirection;
    }
}