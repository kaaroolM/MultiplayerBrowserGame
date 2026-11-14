package karol.multiplayertest.Util;

import karol.multiplayertest.LobbyNetworks.Message;
import org.springframework.web.socket.TextMessage;
import tools.jackson.databind.ObjectMapper;

public class MessageHelper {

    private static ObjectMapper objectMapper = new ObjectMapper();

    public static <T> TextMessage convertToTextMessage(Message<T> message) {
        String json = objectMapper.writeValueAsString(message);
        return new TextMessage(json);
    }
}
