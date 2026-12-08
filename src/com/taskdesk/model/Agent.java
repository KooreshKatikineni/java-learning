package com.taskdesk.model;

public class Agent extends User {

    private String department;

    public Agent(int id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Agent: " + getName() +
                ", Email: " + getEmail() +
                ", Department: " + department;
    }
}
