
package com.taskdesk.model;

public class Ticket {

    private static int nextId = 100;

    private int id;
    private String title;
    private String description;
    private String status;
    private Agent assignedAgent;

    public Ticket(String title, String description) {
        this.id = ++nextId;
        this.title = title;
        this.description = description;
        this.status = "OPEN";
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public Agent getAssignedAgent() {
        return assignedAgent;
    }

    public void changeStatus(String newStatus) {
        if (newStatus.equals("OPEN") ||
                newStatus.equals("IN_PROGRESS") ||
                newStatus.equals("CLOSED")) {

            this.status = newStatus;

        } else {
            System.out.println("Invalid ticket status!");
        }
    }

    public void assignAgent(Agent agent) {
        this.assignedAgent = agent;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + id +
                ", Title: " + title +
                ", Description: " + description +
                ", Status: " + status +
                ", Assigned Agent: " +
                (assignedAgent == null ? "Not Assigned" : assignedAgent.getName());
    }
}
