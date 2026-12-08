package com.taskdesk.model;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        TicketManager manager = new TicketManager();

        Agent agent1 = new Agent(
                1, "Rahul", "rahul@gmail.com", "Technical Support"
        );

        Agent agent2 = new Agent(
                2, "Priya", "priya@gmail.com", "Customer Support"
        );

        int commentId = 1;

        while (true) {

            System.out.println("\n===== TASKDESK MENU =====");
            System.out.println("1. Create Ticket");
            System.out.println("2. List Tickets");
            System.out.println("3. Assign Agent");
            System.out.println("4. Change Ticket Status");
            System.out.println("5. Add Comment");
            System.out.println("6. Quit");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter ticket title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();

                    Ticket ticket = manager.createTicket(title, description);

                    System.out.println("Ticket created successfully!");
                    System.out.println(ticket);

                    break;

                case 2:

                    System.out.println("\n===== ALL TICKETS =====");
                    manager.listTickets();

                    break;

                case 3:

                    System.out.print("Enter ticket ID: ");
                    int ticketId = scanner.nextInt();

                    System.out.println("Available Agents:");
                    System.out.println("1. Rahul");
                    System.out.println("2. Priya");

                    System.out.print("Select agent: ");
                    int agentChoice = scanner.nextInt();

                    Agent selectedAgent = null;

                    if (agentChoice == 1) {
                        selectedAgent = agent1;
                    } else if (agentChoice == 2) {
                        selectedAgent = agent2;
                    }

                    if (selectedAgent != null) {
                        manager.assignAgent(ticketId, selectedAgent);
                    } else {
                        System.out.println("Invalid agent selection.");
                    }

                    break;

                case 4:

                    System.out.print("Enter ticket ID: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print(
                            "Enter new status (OPEN, IN_PROGRESS, CLOSED): "
                    );

                    String status = scanner.nextLine();

                    manager.updateStatus(updateId, status);

                    break;

                case 5:

                    System.out.print("Enter ticket ID: ");
                    int commentTicketId = scanner.nextInt();
                    scanner.nextLine();

                    Ticket commentTicket = manager.findTicket(commentTicketId);

                    if (commentTicket != null) {

                        System.out.print("Enter your comment: ");
                        String message = scanner.nextLine();

                        Comment comment = new Comment(
                                commentId++, message, agent1
                        );

                        commentTicket.addComment(comment);

                        System.out.println("Comment added successfully!");

                        System.out.println("\n===== SAVED COMMENTS =====");

                        for (Comment savedComment :
                                commentTicket.getComments()) {

                            System.out.println(savedComment);
                        }

                    } else {
                        System.out.println("Ticket not found.");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using TaskDesk!");

                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid menu choice!");
            }
        }
    }
}










//package com.taskdesk.model;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        Agent agent1 = new Agent(1, "Rahul", "rahul@email.com", "Technical Support");
//        Agent agent2 = new Agent(2, "Priya", "priya@gmail.com", "Customer Support");
//        Customer customer1 = new Customer(3, "Arjun", "arjun@gmail.com", "ABC Technologies");
//
//        System.out.println("===== USERS =====");
//        System.out.println(agent1);
//        System.out.println(agent2);
//        System.out.println(customer1);
//
//        Ticket ticket1 = new Ticket("Urgent Login Issue", "Unable to login");
//        Ticket ticket2 = new Ticket("Payment Issue", "Payment failed");
//        Ticket ticket3 = new Ticket("Email Issue", "Not receiving emails");
//
//        ticket1.assignAgent(agent1);
//        ticket1.changeStatus("IN_PROGRESS");
//
//        ticket2.changeStatus("CLOSED");
//        ticket3.changeStatus("INVALID");
//
//        System.out.println(ticket1);
//        System.out.println(ticket2);
//        System.out.println(ticket3);
//
//        Comment comment1 = new Comment(1, "Please check this issue", customer1);
//
//        System.out.println("\n===== COMMENT =====");
//        System.out.println(comment1);
//
//
//        Notifier consoleNotifier = new ConsoleNotifier();
//        Notifier emailNotifier = new EmailNotifier();
//
//        consoleNotifier.sendNotification("Your ticket has been created!");
//
//        emailNotifier.sendNotification("Your ticket status has been updated!");
//
//
//        TicketFilter urgentTickets = ticket ->
//                ticket.getTitle().contains("Urgent");
//
//
//        TicketFilter agentTickets = ticket ->
//                ticket.getAssignedAgent() != null &&
//                        ticket.getAssignedAgent().getId() == agent1.getId();
//
//        System.out.println("\n===== TICKET FILTERS =====");
//
//        System.out.println("Is ticket1 urgent? " +
//                urgentTickets.filter(ticket1));
//
//        System.out.println("Is ticket1 assigned to agent1? " +
//                agentTickets.filter(ticket1));
//
//        Ticket duplicateTicket = new Ticket(
//                ticket1.getTitle(),
//                ticket1.getDescription()
//        );
//
//        System.out.println("Are tickets equal? " +
//                ticket1.equals(duplicateTicket));
//    }
//}
