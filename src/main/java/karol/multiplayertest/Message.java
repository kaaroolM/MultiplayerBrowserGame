package karol.multiplayertest;

public class Message<T> {


    //ALL MESSAGE TYPES SO FAR:
    //CONNECTED, GAMESTATE, PLAYERCOUNT
    private String messageType;
    private T messageData;

    public Message(String type, T data){
        this.messageType = type;
        this.messageData = data;
    }

    public String getMessageType(){
        return messageType;
    }

    public T getMessageData(){
        return messageData;
    }
}
