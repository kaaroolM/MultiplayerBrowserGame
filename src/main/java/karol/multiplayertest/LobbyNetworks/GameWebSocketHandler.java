package karol.multiplayertest.LobbyNetworks;

import karol.multiplayertest.Player;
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
        // uri:    "ws://localhost:8080/game?code=" + lobbyCode +"&playerID=" + playerID

        String URI =  String.valueOf(session.getUri());

        String lobbyCode = URI.substring(
                URI.indexOf("code=") + 5,
                URI.indexOf("&playerID=")
        );
        String playerID = URI.substring(
                URI.indexOf("ID=") + 3
        );

        System.out.println("Attempting to start lobby: " + lobbyCode + ", playerID: " + playerID);
        Lobby lobby = lobbyManager.getLobbyFromCode(lobbyCode);
        lobby.joinLobby(playerID, session);
        lobby.startGame();
    }


    //used for receiving messages
    @Override
    protected void handleTextMessage(
            WebSocketSession session,
            TextMessage message) throws IOException {

        //The URI contains lobby code and playerID
        String URI =  String.valueOf(session.getUri());

        String lobbyCode = URI.substring(
                URI.indexOf("code=") + 5,
                URI.indexOf("&playerID=")
        );
        String playerID = URI.substring(
                URI.indexOf("ID=") + 3
        );

        Lobby lobby = lobbyManager.getLobbyFromCode(lobbyCode);


        String json = message.getPayload();
        Message<?> recievedMessage = objectMapper.readValue(json, Message.class);

        //Read recieved messages
        switch (recievedMessage.getMessageType()){
            case MessageType.INPUT:
                readInput(lobby, json, playerID);
            case MessageType.UPGRADE_SELECTION:

        }


    }

    private void readUpgradeSelection(Lobby lobby, String json, String playerID, Message<?> recievedMessage) {
        Message<Integer> inputMessage =
                objectMapper.readValue(
                        json,
                        new TypeReference<Message<Integer>>() {}
                );

        Player player =  lobby.getPlayerHandler().getPlayer(playerID);
        //The integer will represent the index of the card, in the card selection choice.
    }
    private void readInput(Lobby lobby, String json, String playerID){
        System.out.println("INPUT JSON: " + json);
        Message<InputData> inputMessage =
                objectMapper.readValue(
                        json,
                        new TypeReference<Message<InputData>>() {}
                );

        Player player =  lobby.getPlayerHandler().getPlayer(playerID);

        player.setInputsHeld(inputMessage.getMessageData().getWasdKeys());
        player.setLookDirection(inputMessage.getMessageData().getMouseDirection());
    }

}
