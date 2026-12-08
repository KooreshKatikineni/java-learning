package com.taskdesk.model;

import org.w3c.dom.ls.LSOutput;

public class ConsoleNotifier implements Notifier {

    @Override
    public void sendNotification(String message) {
        System.out.println("Console Notification: " + message);
    }
}
