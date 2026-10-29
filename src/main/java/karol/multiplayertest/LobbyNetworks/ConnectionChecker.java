package karol.multiplayertest.LobbyNetworks;

import org.springframework.web.socket.WebSocketSession;

import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class ConnectionChecker {

    //UNFINISHED ---------------------------------------------
    
    //(variables are set in milliseconds)
    private static final int maxCheckDuration = 3000;
    private static final int checkRate = 500;


    /**
     * Repeatedly checks for a short time if all sessions become open.
     * If not, it "cleans" them by removing the entry.
     * Then executes the given function.
     * Used for slight delays in joining the started game, avoiding sending messages to sessions not opened yet.
     * @param sessionMap that maps PlayerID to their session
     * @param toRun is the given function/method to execute.
     */
    public static void executeAndClean(Map<String, WebSocketSession> sessionMap,
                                          Runnable toRun){
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        if (sessionMap.isEmpty()) return;

        //Wrapper so I can pass by reference
        AtomicInteger elapsedTime =  new AtomicInteger(0);
        AtomicBoolean allConnected = new AtomicBoolean(false);

        //Check every [checkRate] ms
        scheduler.scheduleAtFixedRate(
                () -> {
                    allConnected.set(check(sessionMap, elapsedTime));
                    if (allConnected.get()) scheduler.close();
                    if (elapsedTime.get() >= maxCheckDuration) scheduler.close();
                },
                0,
                checkRate,
                TimeUnit.MILLISECONDS);

        if (allConnected.get()) {
            toRun.run();
            return;
        }
        String[] playerIDs = sessionMap.keySet().toArray(new String[0]);
        for (String playerID : playerIDs) {
            WebSocketSession session = sessionMap.get(playerID);
            if (session != null && !session.isOpen()) {
                sessionMap.remove(playerID);
            }
        }
        toRun.run();
    }

    private static boolean check(Map<String, WebSocketSession> sessionMap, AtomicInteger elapsedTime){
        elapsedTime.addAndGet(checkRate);
        for (Map.Entry<String,WebSocketSession> entry : sessionMap.entrySet()){
            if (!entry.getValue().isOpen()) return false;
        }
        return true;
    }
}
