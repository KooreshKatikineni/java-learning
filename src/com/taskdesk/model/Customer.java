package com.taskdesk.model;

public class Customer extends User {

    private String companyName;

    public Customer(int id, String name, String email, String companyName) {
        super(id, name, email);
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }

    @Override
    public String toString() {
        return "Customer: " + getName() +
                ", Email: " + getEmail() +
                ", Company: " + companyName;
    }
}
