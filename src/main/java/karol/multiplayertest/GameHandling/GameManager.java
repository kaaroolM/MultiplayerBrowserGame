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

    private final PlayerHandler playerHandler;
    private GameRoundManager roundManager;

    private final Lobby lobby;
    private final BulletPool bulletPool;

    //Object mapper used for JSON.
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final GameState gameState = new GameState(new ArrayList<>(), new ArrayList<>());

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    public GameManager(PlayerHandler playerHandler, Lobby lobby){

        this.playerHandler = playerHandler;
        this.lobby = lobby;
        bulletPool = new BulletPool();

    }
    public void update(double deltaTime) throws IOException {

        if (!lobby.hasGameStarted() || !roundManager.isRoundActive()) return;
        //Move players
        List<Player> players = playerHandler.getPlayers();
        for (int i = 0; i < players.size(); i++){
            Player player = players.get(i);

            //Inputs[] = [w,a,s,d,space]
            boolean[] inputs = player.getInputsHeld();
            player.move_Acceleration(deltaTime);
            if (inputs[4]){
                player.shoot(deltaTime,bulletPool);
            }
        }

        //Move bullets
        for (int i = 0; i < bulletPool.getActiveBullets().size(); i++){
            Bullet bullet = bulletPool.getActiveBullets().get(i);
            bullet.move(deltaTime);
            if (bullet.getPosition().x > 1750 || bullet.getPosition().y > 1050) bulletPool.deactivateBullet(bullet);

            //check collisions between bullets and players
            for (int k = 0; k < players.size(); k++){
                Player player = players.get(k);

                //if enemy bullet and collides
                if (!Objects.equals(player.getPlayerID(), bullet.getOwner()) &&
                        CollisionChecker.collisionCheck_Center(player.getPosition(), player.getSize(), bullet.getPosition(), bullet.getSize())){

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
        if (!roundManager.roundEnded()) return;

        //Send all players the upgrade json

        for (String playerID : lobby.getPlayerIDs()){

            WebSocketSession session = lobby.getPlayerHandler().getSession(playerID);
            if (!session.isOpen()) continue;
            String json = objectMapper.writeValueAsString(
                    new Message<>(MessageType.UPGRADE_SELECTION,
                            roundManager.getPlayerUpgrades(playerID))
            );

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

    public PlayerHandler getPlayerHandler(){
        return playerHandler;
    }

    public void startGame(){

        //run the game at 60fps in server
        System.out.println("/// GAME STARTED!!!!!!!! ");
        scheduler.scheduleAtFixedRate(() -> {
            try {
                gameLoop(System.nanoTime());
            } catch (Exception e) {
                e.printStackTrace();
            }
        },0,1_000_000_000 / 60, TimeUnit.NANOSECONDS);

        roundManager = new GameRoundManager(playerHandler.getPlayers());
    }

    public void selectUpgrade(String playerID, int index){
        Upgrade upgrade = roundManager.getPlayerUpgrade(playerID, index);
        Player player = lobby.getPlayerHandler().getPlayer(playerID);
        player.getPlayerStats().addUpgrade(upgrade);
    }
}
