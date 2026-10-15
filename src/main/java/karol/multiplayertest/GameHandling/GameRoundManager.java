package karol.multiplayertest.GameHandling;

import karol.multiplayertest.Player;
import karol.multiplayertest.Upgrade;
import karol.multiplayertest.UpgradeRegistry;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameRoundManager {
    private int roundNumber = 1;
    private Map<String, Integer> playerPoints = new HashMap<>();
    private List<Player> playerList;
    private boolean roundActive = false;

    /*
    Things to consider:

    Only 1 player must be alive for the round to end.
    During upgrade selection, round will be inactive.
    roundActive will only go back to true, if all players chose an upgrade.

    Therefore, we should get a message from every playerID connected to the lobby
    with message type of UPGRADE_SELECTION,

    the index will be the index of the upgrade in that List<Upgrade>
     */
    public GameRoundManager(@NonNull List<Player> playerList){
        this.playerList = playerList;
        for (Player player : playerList){
            playerPoints.put(player.getPlayerID(), 0);
        }
    }

    private void addPointToPlayer(Player player){
       playerPoints.put(
               player.getPlayerID(),
               playerPoints.get(player.getPlayerID()) + 1
       );
    }

    public Player checkForWinner(){
        boolean foundPlayerAlive = false;
        Player potentialWinner = null;
        for (Player player : playerList){
            if (player.getHealth() > 0 && !foundPlayerAlive){
                foundPlayerAlive = true;
                potentialWinner = player;
            }
            else if (player.getHealth() > 0){
                return null;
            }
        }
        return potentialWinner;
    }
    private List<Upgrade> generateUpgradeSelection(int selectionAmount){
        //We must keep List<Upgrade> potentially in order to recognize what index the upgrade lies in
        List<Upgrade> upgrades = new ArrayList<>();
        for (int i = 0; i < selectionAmount; i++){
            upgrades.add(UpgradeRegistry.retrieveRandomUpgrade());
        }
        return upgrades;
    }
}