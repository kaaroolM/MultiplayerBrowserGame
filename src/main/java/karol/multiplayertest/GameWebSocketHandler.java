package karol.multiplayertest;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;

public class GameWebSocketHandler extends TextWebSocketHandler {

    private GameManager gameManager = new GameManager();
    private ObjectMapper objectMapper = new ObjectMapper();
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws IOException {
        System.out.println("Player connected!  id: " + session.getId());

        //Convert message object to json
        Message message = new Message<String>("CONNECTED", session.getId());
        String json = objectMapper.writeValueAsString(message);

        session.sendMessage(new TextMessage(json));

        gameManager.getPlayerHandler().addPlayer(new Player(session.getId()));
        gameManager.addSession(session);
        gameManager.startGame();
    }


    //used for receiving messages
    @Override
    protected void handleTextMessage(
            WebSocketSession session,
            TextMessage message) throws IOException {

        String json = message.getPayload();
        Message<?> recievedMessage = objectMapper.readValue(json, Message.class);

        if (recievedMessage.getMessageType().equals("INPUT")){
            //System.out.println(json);
            //System.out.println(recievedMessage.getMessageType() + ": " + recievedMessage.getMessageData());
            Message<InputData> inputMessage =
                    objectMapper.readValue(
                            json,
                            new TypeReference<Message<InputData>>() {}
                    );




            Player player =  gameManager.getPlayerHandler().getPlayer(session.getId());

            player.setInputsHeld(inputMessage.getMessageData().getWasdKeys());
            player.setLookDirection(inputMessage.getMessageData().getMouseDirection());
        }


    }
}