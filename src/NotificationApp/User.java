package NotificationApp;

import java.util.ArrayList;

public class User {
    private String phoneName;
    private String networkProvider;
    ArrayList<Message> messages = new ArrayList<>();

    public User(String phoneName, String networkProvider, ArrayList<Message> messages) {
        this.phoneName = phoneName;
        this.networkProvider = networkProvider;
        this.messages = messages;
    }

    public User(String networkProvider) {
        this.networkProvider = networkProvider;
    }

    public Message sendMessage(String messagetype, String content) {

        Message message = new Message();
        message.setMessageType(NotificationChannel.valueOf(messagetype));
        message.setContent(content);
        return message;

    }

}
