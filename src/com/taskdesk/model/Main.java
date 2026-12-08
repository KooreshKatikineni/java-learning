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

        Ticket ticket1 = new Ticket("Urgent Login Issue", "Unable to login");
        Ticket ticket2 = new Ticket("Payment Issue", "Payment failed");
        Ticket ticket3 = new Ticket("Email Issue", "Not receiving emails");

        ticket1.assignAgent(agent1);
        ticket1.changeStatus("IN_PROGRESS");

        ticket2.changeStatus("CLOSED");
        ticket3.changeStatus("INVALID");

        System.out.println(ticket1);
        System.out.println(ticket2);
        System.out.println(ticket3);

        Comment comment1 = new Comment(1, "Please check this issue", customer1);

        System.out.println("\n===== COMMENT =====");
        System.out.println(comment1);


        Notifier consoleNotifier = new ConsoleNotifier();
        Notifier emailNotifier = new EmailNotifier();

        consoleNotifier.sendNotification("Your ticket has been created!");

        emailNotifier.sendNotification("Your ticket status has been updated!");


        TicketFilter urgentTickets = ticket ->
                ticket.getTitle().contains("Urgent");


        TicketFilter agentTickets = ticket ->
                ticket.getAssignedAgent() != null &&
                        ticket.getAssignedAgent().getId() == agent1.getId();

        System.out.println("\n===== TICKET FILTERS =====");

        System.out.println("Is ticket1 urgent? " +
                urgentTickets.filter(ticket1));

        System.out.println("Is ticket1 assigned to agent1? " +
                agentTickets.filter(ticket1));



    }
}
