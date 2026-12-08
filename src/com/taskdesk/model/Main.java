package com.taskdesk.model;

public class Main {

    public static void main(String[] args) {

        Agent agent1 = new Agent(1, "Rahul", "rahul@email.com", "Technical Support");
        Agent agent2 = new Agent(2, "Priya", "priya@gmail.com", "Customer Support");
        Customer customer1 = new Customer(3, "Arjun", "arjun@gmail.com", "ABC Technologies");

        System.out.println("===== USERS =====");
        System.out.println(agent1);
        System.out.println(agent2);
        System.out.println(customer1);

        Ticket ticket1 = new Ticket(101, "Login Issue", "Unable to login");
        Ticket ticket2 = new Ticket(102, "Payment Issue", "Payment failed");
        Ticket ticket3 = new Ticket(103, "Email Issue", "not receiving emails");
        Ticket ticket4 = new Ticket(104, "Account Issue", "Account is locked");
        Ticket ticket5 = new Ticket(105, "Profile Issue", "Unable to update profile");

        System.out.println("\n===== TICKETS =====");
        System.out.println(ticket1);
        System.out.println(ticket2);
        System.out.println(ticket3);
        System.out.println(ticket4);
        System.out.println(ticket5);

        Comment comment1 = new Comment(1, "Please check this issue", customer1);

        System.out.println("\n===== COMMENT =====");
        System.out.println(comment1);

    }
}
