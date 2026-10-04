package karol.multiplayertest;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
public class LobbyWebSocketHandler extends TextWebSocketHandler {

    private LobbyManager lobbyManager;
    private ObjectMapper objectMapper = new ObjectMapper();

    public LobbyWebSocketHandler(LobbyManager lobbyManager){
        this.lobbyManager = lobbyManager;
    }
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws IOException {


        String sessionId = session.getId();

        // get lobby code from the WebSocket URI

        int lobbyCodeLength = 4;
        String URI =  String.valueOf(session.getUri());
        String lobbyCode = URI.substring(URI.length() - lobbyCodeLength);

        System.out.println(
                "finding lobby... " + lobbyCode
        );
        lobbyManager.printInfo();

        //Join lobby if it exists.
        if (lobbyManager.lobbyExists(lobbyCode)) {
            joinLobby(session,lobbyCode);
        }
        /*

        //gameManager.addSession(session);
        //gameManager.startGame();
         */
    }

    private void joinLobby(WebSocketSession session, String lobbyCode) throws IOException {
        Lobby lobby = lobbyManager.getLobbyFromCode(lobbyCode);


        System.out.println(
                session.getId() + " joined lobby " + lobbyCode + " /// Current lobby size: " + lobby.getLobbySize()
        );
        //
        String id = "XXXX";
        if ( !lobby.getPlayerHandler().sessionExists(session)){

            id = PlayerHandler.generatePlayerID();
            System.out.println("///// PlayerID created! connecting " + id + " to " + session.getId());

            lobbyManager.joinLobby(id, session , lobbyCode);
        }

        for (String playerID : lobby.getPlayerIDs()){
            //Remember to use lobbySession here, not session
            WebSocketSession lobbySession = lobby.getPlayerHandler().getSession(playerID);

            System.out.println("Trying to get lobby session for playerID: " + playerID);
            //lobby.getPlayerHandler().debug();
            if (lobby.getLobbySize() == 1) lobby.setLobbyOwner(playerID); //First one in lobby is always the owner

            Message<ConnectionData> message = new Message<>(MessageType.CONNECTED, new ConnectionData(playerID, lobby.getLobbySize(),
                    playerID.equals(lobby.getLobbyOwner()) ));


            String json = objectMapper.writeValueAsString(message);
            lobbySession.sendMessage(MessageHelper.convertToTextMessage(message));

            System.out.println("SENDING MESSAGE : " + json + " to " + lobbySession.getId());
        }
    }

    //used for receiving messages
    @Override
    protected void handleTextMessage(
            WebSocketSession session,
            TextMessage message) throws IOException {



    }
}