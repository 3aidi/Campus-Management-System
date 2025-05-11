package utils;

public interface Notifiable {
    void receiveNotification(String message);
    void readMessages();
    String getEmail();
}
