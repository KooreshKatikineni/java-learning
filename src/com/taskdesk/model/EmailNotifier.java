package com.taskdesk.model;

public class EmailNotifier implements Notifier {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notifier: " + message);
    }
}
