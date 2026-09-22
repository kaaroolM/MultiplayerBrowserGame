package karol.multiplayertest;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
public class GameWebSocketHandler extends TextWebSocketHandler {

    private LobbyManager lobbyManager;
    private ObjectMapper objectMapper = new ObjectMapper();

    public GameWebSocketHandler(LobbyManager lobbyManager){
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
            Lobby lobby = lobbyManager.getLobbyFromCode(lobbyCode);

            lobbyManager.joinLobby(session, lobbyCode);

            System.out.println(
                    sessionId + " joined lobby " + lobbyCode + " /// Current lobby size: " + lobby.getLobbySize()
            );

            if (lobby.getLobbySize() == 1) lobby.setLobbyOwner(session); //First one in lobby is always the owner

            for (WebSocketSession lobbySession : lobby.getSessions()){
                //Remember to use lobbySession here, not session

                String playerID = "XXXX";
                if ( !lobby.getPlayerHandler().sessionExists(lobbySession.getId())){
                    playerID = PlayerHandler.generatePlayerID();
                    lobby.getPlayerHandler().linkSessionToPlayerID(lobbySession.getId(), playerID);
                }
                else{
                    playerID = lobby.getPlayerHandler().getPlayerID(lobbySession.getId());
                }
                Message<ConnectionData> message = new Message<>("CONNECTED", new ConnectionData(playerID, lobby.getLobbySize(),
                        lobbySession == lobby.getLobbyOwner()));

                String json = objectMapper.writeValueAsString(message);
                lobbySession.sendMessage(new TextMessage(json));
                System.out.println("SENDING MESSAGE : " + json + " to " + lobbySession.getId());
            }
        }
        /*

        //gameManager.addSession(session);
        //gameManager.startGame();
         */
    }


    //used for receiving messages
    @Override
    protected void handleTextMessage(
            WebSocketSession session,
            TextMessage message) throws IOException {

        String json = message.getPayload();
        Message<?> recievedMessage = objectMapper.readValue(json, Message.class);

        if (recievedMessage.getMessageType().equals("INPUT")){

            Message<InputData> inputMessage =
                    objectMapper.readValue(
                            json,
                            new TypeReference<Message<InputData>>() {}
                    );

            //Player player =  gameManager.getPlayerHandler().getPlayer(session.getId());

            //player.setInputsHeld(inputMessage.getMessageData().getWasdKeys());
            //player.setLookDirection(inputMessage.getMessageData().getMouseDirection());
        }


    }
}