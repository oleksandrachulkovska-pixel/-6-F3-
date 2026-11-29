package org.example.collections;

public class TicketPrinter implements Printer<Ticket> {

    @Override
    public void print(Ticket ticket) {
        System.out.println(ticket);
    }
}