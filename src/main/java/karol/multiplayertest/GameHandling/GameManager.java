package karol.multiplayertest.GameHandling;



import karol.multiplayertest.Core.Updatable;
import karol.multiplayertest.GameHandling.bullet.Bullet;
import karol.multiplayertest.GameHandling.bullet.BulletPool;
import karol.multiplayertest.Player.Player;
import karol.multiplayertest.Player.PlayerHandler;
import karol.multiplayertest.Upgrade.Upgrade;
import karol.multiplayertest.LobbyNetworks.Lobby;
import karol.multiplayertest.LobbyNetworks.Message;
import karol.multiplayertest.LobbyNetworks.MessageType;
import karol.multiplayertest.Util.MessageHelper;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Stack;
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

    private final GameState gameState = new GameState(new ArrayList<>(), new ArrayList<>());

    private boolean isUpdating = true;

    private final List<Updatable> updatables = new ArrayList<>();
    private final Stack<Updatable> UpdatablesToAdd = new Stack<>();

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    public GameManager(PlayerHandler playerHandler, Lobby lobby){
        this.playerHandler = playerHandler;
        this.lobby = lobby;
        bulletPool = new BulletPool(this);
    }

    /**
     * @param deltaTime in seconds
     */
    public void update(double deltaTime) throws IOException {
        try {
        if (!isUpdating) return;

        if (!roundManager.isRoundActive() || roundManager.roundEnded()) {
            sendUpgrades();
            isUpdating = false;
            return;
        }

        for (Updatable updatable : updatables) {
            updatable.update(deltaTime);
        }

        for (int i = 0; i < bulletPool.getActiveBullets().size(); i++){
            Bullet bullet = bulletPool.getActiveBullets().get(i);

            //check collisions between bullets and players
            for (int k = 0; k < playerHandler.getPlayers().size(); k++){
                Player player = playerHandler.getPlayers().get(k);

                //if enemy bullet and collides
                if (!Objects.equals(player.getPlayerID(), bullet.getOwner()) &&
                        CollisionChecker.collisionCheck_Center(player.getPosition(), player.getSize() + 2, bullet.getPosition(), bullet.getSize())){

                    player.damage(bullet.getBulletStats().getDamage(),deltaTime);
                }
            }
        }

        //update GameState
        gameState.setGameState(bulletPool.getActiveBullets(), playerHandler.getPlayers());

        //Send messages
        for (String playerID : lobby.getPlayerIDs()){
            WebSocketSession session = lobby.getPlayerHandler().getSession(playerID);
            if (!session.isOpen()) continue;

            Message<GameState> message = new Message<GameState>(MessageType.GAMESTATE, gameState);
            session.sendMessage(MessageHelper.convertToTextMessage(message));
        }
        } finally {
            //Add all updatables to be added
            while (!UpdatablesToAdd.empty()) {
                updatables.add(UpdatablesToAdd.pop());
            }
        }
    }

    private void sendUpgrades() throws IOException {
        for (String playerID : lobby.getPlayerIDs()){

            WebSocketSession session = lobby.getPlayerHandler().getSession(playerID);

            Message<List<Upgrade>> message = new Message<>(MessageType.UPGRADE_SELECTION,
                    roundManager.getPlayerUpgrades(playerID));

            session.sendMessage(MessageHelper.convertToTextMessage(message));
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
        if (player != null) player.addUpgrade(upgrade);

        if (roundManager.isRoundActive()) {
            setUpdating(true);
        }
    }

    public void setUpdating(boolean updating){
        isUpdating = updating;
    }

    public void registerUpdatable(Updatable updatable){
        UpdatablesToAdd.push(updatable);
    }

    public BulletPool getBulletPool(){
        return bulletPool;
    }
}
