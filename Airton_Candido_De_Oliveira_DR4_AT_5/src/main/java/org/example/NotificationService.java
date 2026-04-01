package org.example;



public class NotificationService {
    public void notifyUser(NotificationEnum channel, String message) {
        switch (channel) {
            case EMAIL:
                System.out.println("Sending EMAIL: " + message);
                break;
            case SMS:
                System.out.println("Sending SMS: " + message);
                break;
            case PUSH:
                System.out.println("Sending PUSH: " + message);
                break;
        }
    }
}
