package karol.multiplayertest.LobbyNetworks;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer{

    private final LobbyWebSocketHandler lobbyWebSocketHandler;
    private final GameWebSocketHandler gameWebSocketHandler;

    public WebSocketConfig(LobbyWebSocketHandler lobbyWebSocketHandler, GameWebSocketHandler gameWebSocketHandler) {
        this.lobbyWebSocketHandler = lobbyWebSocketHandler;
        this.gameWebSocketHandler = gameWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(
            WebSocketHandlerRegistry registry) {

        registry.addHandler(
                gameWebSocketHandler,
                "/game"
        ).setAllowedOrigins("*");

        registry.addHandler(
                lobbyWebSocketHandler,
                "/lobby"
        ).setAllowedOrigins("*");

        //When someone connects to "/game" the connection is given to the GameWebSocketHandler class
    }
}
