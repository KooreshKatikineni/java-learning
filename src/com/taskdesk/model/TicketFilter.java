package com.taskdesk.model;

@FunctionalInterface
public interface TicketFilter {

    boolean filter(Ticket ticket);
}
