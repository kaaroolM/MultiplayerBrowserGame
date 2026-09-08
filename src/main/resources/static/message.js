
export class Message {
    constructor(messageType, messageData) {
        this.messageType = messageType;
        this.messageData = messageData;
    }

    getMessageType(){
        return messageType;
    }

    getMessageData(){
        return messageData;
    }
}