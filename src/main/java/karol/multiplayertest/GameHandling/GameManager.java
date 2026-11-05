package karol.multiplayertest.GameHandling;


import karol.multiplayertest.*;
import karol.multiplayertest.LobbyNetworks.Lobby;
import karol.multiplayertest.LobbyNetworks.Message;
import karol.multiplayertest.LobbyNetworks.MessageType;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GameManager {

    //Different lobbies won't change map dimensions for now
    public final static int MAP_WIDTH = 1750;
    public final static int MAP_HEIGHT = 1050;

    private final PlayerHandler playerHandler;
    private GameRoundManager roundManager;

    private final Lobby lobby;
    private final BulletPool bulletPool;

    //Object mapper used for JSON.
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final GameState gameState = new GameState(new ArrayList<>(), new ArrayList<>());

    private boolean isUpdating = true;

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    public GameManager(PlayerHandler playerHandler, Lobby lobby){
        this.playerHandler = playerHandler;
        this.lobby = lobby;
        bulletPool = new BulletPool();
    }

    /**
     * @param deltaTime in seconds
     */
    public void update(double deltaTime) throws IOException {
        if (!isUpdating) return;

        if (!roundManager.isRoundActive() || roundManager.roundEnded()) {
            sendUpgrades();
            isUpdating = false;
            return;
        }
        //Move players
        List<Player> players = playerHandler.getPlayers();
        for (int i = 0; i < players.size(); i++){
            Player player = players.get(i);

            //Inputs[] = [w,a,s,d,space]
            boolean[] inputs = player.getInputsHeld();
            player.move_Acceleration(deltaTime);
            player.regenerate(deltaTime);
            if (inputs[4]){
                player.shoot(deltaTime,bulletPool);
            }
        }

        //Move bullets
        for (int i = 0; i < bulletPool.getActiveBullets().size(); i++){
            Bullet bullet = bulletPool.getActiveBullets().get(i);
            if (!bullet.isActive()) {
                bulletPool.deactivateBullet(bullet);
                i--;
                continue;
            }
            bullet.move(deltaTime);
            if (OutOfBoundsChecker.isOutOfBounds(bullet.getPosition())) {
                bulletPool.deactivateBullet(bullet);
                i--;
                continue;
            }

            //check collisions between bullets and players
            for (int k = 0; k < players.size(); k++){
                Player player = players.get(k);

                //if enemy bullet and collides
                if (!Objects.equals(player.getPlayerID(), bullet.getOwner()) &&
                        CollisionChecker.collisionCheck_Center(player.getPosition(), player.getSize() + 2, bullet.getPosition(), bullet.getSize())){

                    player.damage(bullet.getBulletStats().getDamage(),deltaTime);
                }
            }
        }

        //update GameState
        gameState.setGameState(bulletPool.getActiveBullets(), players);

        //Send messages
        for (String playerID : lobby.getPlayerIDs()){
            WebSocketSession session = lobby.getPlayerHandler().getSession(playerID);
            if (!session.isOpen()) continue;
            String json = objectMapper.writeValueAsString(
                    new Message<GameState>(MessageType.GAMESTATE, gameState)
            );

            session.sendMessage(new TextMessage(json));
        }
    }

    private void sendUpgrades() throws IOException {
        for (String playerID : lobby.getPlayerIDs()){

            WebSocketSession session = lobby.getPlayerHandler().getSession(playerID);

            String json = objectMapper.writeValueAsString(
                    new Message<>(MessageType.UPGRADE_SELECTION,
                            roundManager.getPlayerUpgrades(playerID))
            );

            //There might be potential that old sessions for lobby aren't up to date with new sessions
            //There is bug where a session says its closed but its open??
            //Possible race condition where new session hasn't been assigned yet

            //Solution: check if open, and keep retrying until its open until like 3 seconds pass.
            session.sendMessage(new TextMessage(json));
        }
    }
    private double lastTime = 0;

    public void gameLoop(double currentTime) throws IOException {
        //in microseconds
        double deltaTime = (currentTime - lastTime) / 1000;
        lastTime = currentTime;
        //convert deltaTime to seconds.
        update(deltaTime / 1_000_000);
    }

    private static final int FPS = 75;
    public void startGame(){

        //run the game at 60fps in server
        System.out.println("GAME STARTED");
        roundManager = new GameRoundManager(playerHandler, bulletPool);
        scheduler.scheduleAtFixedRate(() -> {
            try {
                if (lobby.size() <= 1) scheduler.close();
                lobby.getPlayerHandler().applyDisconnects();
                gameLoop(System.nanoTime());
            } catch (Exception e) {
                e.printStackTrace();
            }
        },0,1_000_000_000 / FPS, TimeUnit.NANOSECONDS);
    }

    public void selectUpgrade(String playerID, int index){
        Upgrade upgrade = roundManager.selectPlayerUpgrade(playerID, index);
        Player player = lobby.getPlayerHandler().getPlayer(playerID);
        player.getPlayerStats().addUpgrade(upgrade);

        if (roundManager.isRoundActive()) {
            setUpdating(true);
        }
    }

    public void setUpdating(boolean updating){
        isUpdating = updating;
    }
}
