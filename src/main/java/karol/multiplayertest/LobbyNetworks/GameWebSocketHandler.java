package karol.multiplayertest.LobbyNetworks;

import karol.multiplayertest.Player.Player;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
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

        Lobby lobby = lobbyManager.getLobbyFromCode(lobbyCode);
        if (lobby == null) return;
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
                break;
            case MessageType.UPGRADE_SELECTION:
                readUpgradeSelection(lobby,json,playerID);
                break;

        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus){
        String URI =  String.valueOf(session.getUri());

        String lobbyCode = URI.substring(
                URI.indexOf("code=") + 5,
                URI.indexOf("&playerID=")
        );
        String playerID = URI.substring(
                URI.indexOf("ID=") + 3
        );

        Lobby lobby = lobbyManager.getLobbyFromCode(lobbyCode);

        System.out.println("Player " + playerID + " has left the lobby " + lobbyCode);
        lobby.getPlayerHandler().disconnectPlayer(playerID);

    }

    private void readUpgradeSelection(Lobby lobby, String json, String playerID) {

        Message<Integer> inputMessage =
                objectMapper.readValue(
                        json,
                        new TypeReference<Message<Integer>>() {}
                );
        lobby.getGameManager().selectUpgrade(playerID,inputMessage.getMessageData());

        //The integer will represent the index of the card, in the card selection choice.
    }
    private void readInput(Lobby lobby, String json, String playerID){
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
