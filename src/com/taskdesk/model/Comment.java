package com.taskdesk.model;

public class Comment {

    private int id;
    private String message;
    private User author;

    public Comment(int id, String message, User author) {
        this.id = id;
        this.message = message;
        this.author = author;;
    }

    public int getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public User getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Comment ID: " + id +
                ", Message: " + message +
                ", Author: " + author.getName();
    }
}
