package karol.multiplayertest.GameHandling;

import karol.multiplayertest.GameHandling.bullet.BulletPool;
import karol.multiplayertest.Player.Player;
import karol.multiplayertest.Player.PlayerHandler;
import karol.multiplayertest.Upgrade.Upgrade;
import karol.multiplayertest.Upgrade.UpgradeRegistry;
import org.jspecify.annotations.NonNull;

import java.util.*;

public class GameRoundManager {
    private int roundNumber = 1;
    private Map<String, Integer> playerPoints = new HashMap<>();
    private Map<String, List<Upgrade>> playerUpgrades = new HashMap<>();

    private Set<String> playerResponses = new HashSet<>();

    private final PlayerHandler playerHandler;
    private final BulletPool bulletPool;
    private boolean roundActive = false;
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
    public GameRoundManager(@NonNull PlayerHandler playerHandler, @NonNull BulletPool bulletPool) {
        this.playerHandler = playerHandler;
        this.bulletPool = bulletPool;
        for (Player player : playerHandler.getPlayers()) {
            playerPoints.put(player.getPlayerID(), 0);
        }
        generateUpgrades();

        playerUpgrades.forEach((playerId, upgrades) -> {
            upgrades.forEach(System.out::println);
        });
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
        for (Player player : playerHandler.getPlayers()) {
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
        bulletPool.clearBullets();
        playerResponses.clear();
        for (Player player : playerHandler.getPlayers()){
            player.resetHealth();
        }
    }

    private void generateUpgrades(){
        for (Player player : playerHandler.getPlayers()){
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

    public Upgrade selectPlayerUpgrade(String playerID, int index){
        if (index >= UPGRADE_AMOUNT) return null;
        if (!playerUpgrades.containsKey(playerID) || playerResponses.contains(playerID)) return null;

        playerResponses.add(playerID);
        if (playerResponses.size() == playerHandler.getLobbySize()) startRound();

        return playerUpgrades.get(playerID).get(index);
    }

    public boolean isRoundActive(){
        return roundActive;
    }
}