package karol.multiplayertest;


import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GameManager {

    private PlayerHandler playerHandler;

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    public GameManager(){
        scheduler.scheduleAtFixedRate(() -> gameLoop(System.nanoTime()),0,1_000_000_000 / 60, TimeUnit.NANOSECONDS);
        playerHandler = new PlayerHandler();
    }
    public void update(double deltaTime){

        //Move players
        List<Player> players = playerHandler.getPlayers();
        for (Player player : players){
            // w, a, s, d
            boolean[] inputs = player.getInputsHeld();
            if (inputs[0]) player.getPosition().y += player.getSpeed() * deltaTime;
            if (inputs[1]) player.getPosition().x -= player.getSpeed() * deltaTime;
            if (inputs[2]) player.getPosition().y -= player.getSpeed() * deltaTime;
            if (inputs[3]) player.getPosition().x += player.getSpeed() * deltaTime;
        }

        //Move bullets
        //check collisions between bullets and players
        //update GameState
    }

    private double lastTime = 0;

    public void gameLoop(double currentTime){
        double deltaTime = (currentTime - lastTime) / 1000;
        lastTime = currentTime;
        update(deltaTime);
    }

    public PlayerHandler getPlayerHandler(){
        return playerHandler;
    }
}
