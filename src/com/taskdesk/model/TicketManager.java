package com.taskdesk.model;

import java.util.ArrayList;
import java.util.List;

public class TicketManager {

    private List<Ticket> tickets = new ArrayList<>();

    public Ticket createTicket(String title, String description) {

        Ticket ticket = new Ticket(title, description);

        tickets.add(ticket);

        return ticket;
    }

    public void listTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No tickets available.");
            return;
        }

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }

    public Ticket findTicket(int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getId() == id) {
                return ticket;
            }
        }

        return null;
    }

    public void assignAgent(int ticketId, Agent agent) {
        Ticket ticket = findTicket(ticketId);

        if (ticket != null) {
            ticket.assignAgent(agent);
            System.out.println("Agent assigned successfully.");
        } else {
            System.out.println("Ticket not found.");
        }
    }

    public void updateStatus(int ticketId, String status) {
        Ticket ticket = findTicket(ticketId);

        if (ticket != null) {
            ticket.changeStatus(status);
        } else {
            System.out.println("Ticket not found.");
        }
    }
}
