package karol.multiplayertest.LobbyNetworks;

public class Message<T> {

    private MessageType messageType;
    private T messageData;

    public Message(MessageType type, T data){
        this.messageType = type;
        this.messageData = data;
    }

    public MessageType getMessageType(){
        return messageType;
    }

    public T getMessageData(){
        return messageData;
    }
}
