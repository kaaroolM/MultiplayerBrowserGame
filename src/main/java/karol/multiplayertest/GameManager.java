package karol.multiplayertest;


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

    private PlayerHandler playerHandler;
    private Lobby lobby;
    private BulletPool bulletPool;

    //Object mapper used for JSON.
    private ObjectMapper objectMapper = new ObjectMapper();
    private GameState gameState = new GameState(new ArrayList<>(), new ArrayList<>());

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    public GameManager(PlayerHandler playerHandler, Lobby lobby){

        this.playerHandler = playerHandler;
        this.lobby = lobby;
        bulletPool = new BulletPool();

    }
    public void update(double deltaTime) throws IOException {

        //Move players
        List<Player> players = playerHandler.getPlayers();
        for (int i = 0; i < players.size(); i++){
            Player player = players.get(i);
            // w, a, s, d
            boolean[] inputs = player.getInputsHeld();
            //converting microseconds to seconds.
            if (inputs[0]) player.getPosition().y -= player.getSpeed() * deltaTime;
            if (inputs[1]) player.getPosition().x -= player.getSpeed() * deltaTime;
            if (inputs[2]) player.getPosition().y += player.getSpeed() * deltaTime;
            if (inputs[3]) player.getPosition().x += player.getSpeed() * deltaTime;
            player.getPosition().x  = Math.clamp(player.getPosition().x,0,1750 - player.getSize());
            player.getPosition().y  = Math.clamp(player.getPosition().y,0,1050 - player.getSize());
            if (inputs[4]){

                player.shoot(deltaTime,bulletPool);
            }
        }

        //Move bullets
        for (int i = 0; i < bulletPool.getActiveBullets().size(); i++){
            Bullet bullet = bulletPool.getActiveBullets().get(i);
            bullet.move(deltaTime);
            //System.out.println(" moving bullets!     -- active bullets:  " + bulletPool.getActiveBullets().size());
            if (bullet.getPosition().x > 1750 || bullet.getPosition().y > 1050) bulletPool.deactivateBullet(bullet);

            //check collisions between bullets and players
            for (int k = 0; k < players.size(); k++){
                Player player = players.get(k);
                if (!Objects.equals(player.getPlayerID(), bullet.getOwner()) && collisionCheck(player.getPosition(), player.getSize(), bullet.getPosition(), bullet.getSize())){
                    player.damage(10,deltaTime);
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
            //System.out.println("SENDING GAMESTATE MESSAGE: " + json);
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

    private boolean collisionCheck(Vector2 position1, int size1,
                                    Vector2 position2, int size2){
        return  position1.x < position2.x + size2 &&
                position1.x + size1 > position2.x &&
                position1.y < position2.y + size2 &&
                position1.y + size1 > position2.y;

    }


    public void startGame(){
        scheduler.scheduleAtFixedRate(() -> {
            try {
                gameLoop(System.nanoTime());
            } catch (Exception e) {
                e.printStackTrace();
            }
        },0,1_000_000_000 / 60, TimeUnit.NANOSECONDS);
    }
}
