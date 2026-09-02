package karol.multiplayertest;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class GameWebSocketHandler extends TextWebSocketHandler {

    private GameManager gameManager = new GameManager();
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws IOException {
        System.out.println("Player connected!  id: " + session.getId());

        //Convert message object to json
        Message message = new Message("CONNECTED", session.getId());
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(message);

        session.sendMessage(new TextMessage(json));

        gameManager.getPlayerHandler().addPlayer(new Player(session.getId()));
    }


    //used for receiving messages
    @Override
    protected void handleTextMessage(
            WebSocketSession session,
            TextMessage message) throws IOException {

        System.out.println(message.getPayload());

    }
}