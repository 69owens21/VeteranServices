package com.zybooks.veteranservices;

public class Message {
    private String messageId;
    private String senderId;
    private String recieverId;
    private String messageText;
    private long timestamp;

    public Message(String currentUserId, String receiverId, String messageText, long l) {
    }

    public Message(String messageId, String senderId, String receiverId, String messageText) {
        this.senderId = senderId;
        this.recieverId = receiverId;
        this.messageText = messageText;
        this.messageId = messageId;
    }



    public String getMessageText() {
        return messageText;
    }
    public String getSenderId() {
        return senderId;
    }
    public String getReceiverId() {
        return recieverId;
    }
    public String getMessageId() {
        return messageId;
    }
    public long getTimestamp() {
        return timestamp;
    }


}
