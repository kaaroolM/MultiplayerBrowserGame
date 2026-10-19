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
    private Map<String, List<Upgrade>> playerUpgrades = new HashMap<>();

    private List<Player> playerList;
    private boolean roundActive = true;
    private final int UPGRADE_AMOUNT = 3;
    /*
    Things to consider:

    Only 1 player must be alive for the round to end.
    During upgrade selection, round will be inactive.
    roundActive will only go back to true, if all players chose an upgrade.

    Therefore, we should get a message from every playerID connected to the lobby
    with message type of UPGRADE_SELECTION,

    the index given will be the index of the upgrade in that List<Upgrade>

     */
    public GameRoundManager(@NonNull List<Player> playerList){
        this.playerList = playerList;
        for (Player player : playerList){
            playerPoints.put(player.getPlayerID(), 0);
        }
        generateUpgrades();

        System.out.println("Player upgrades -------------- player count: " + playerList.size());
        playerUpgrades.forEach((playerId, upgrades) -> {
            System.out.println("Player: " + playerId);
            upgrades.forEach(System.out::println);
        });
        System.out.println("Player upgrades ////////////////");
        //BUG HERE ---------------- APPARENTLY EMPTY HASHMAP FOR 1 PLAYER

    }

    private void addPointToPlayer(Player player){
       playerPoints.put(
               player.getPlayerID(),
               playerPoints.get(player.getPlayerID()) + 1
       );
    }

    private Player checkForWinner() {

        boolean foundPlayerAlive = false;
        Player potentialWinner = null;
        for (Player player : playerList) {
            if (player.getHealth() > 0 && !foundPlayerAlive) {
                foundPlayerAlive = true;
                potentialWinner = player;
            } else if (player.getHealth() > 0) {
                return null;
            }
        }
        return potentialWinner;
    }

    public boolean roundEnded(){
        Player winner = checkForWinner();
        if (winner == null) return false;
        addPointToPlayer(winner);
        generateUpgrades();
        roundActive = false;
        return true;
    }
    private void startRound(){
        roundActive = true;
    }

    private void generateUpgrades(){
        for (Player player : playerList){
            playerUpgrades.put(player.getPlayerID(), generateUpgradeSelection());
        }
    }

    private List<Upgrade> generateUpgradeSelection(){
        //We must keep List<Upgrade> potentially in order to recognize what index the upgrade lies in
        List<Upgrade> upgrades = new ArrayList<>();
        for (int i = 0; i < UPGRADE_AMOUNT; i++){
            upgrades.add(UpgradeRegistry.retrieveRandomUpgrade());
        }
        return upgrades;
    }

    public List<Upgrade> getPlayerUpgrades(String playerID){
        return playerUpgrades.get(playerID);
    }

    public Upgrade getPlayerUpgrade(String playerID, int index){
        if (index >= UPGRADE_AMOUNT) return null;
        if (!playerUpgrades.containsKey(playerID)) return null;
        System.out.println(playerID + " is getting upgrade with index " + index);
        return playerUpgrades.get(playerID).get(index);
    }

    public boolean isRoundActive(){
        return roundActive;
    }
}