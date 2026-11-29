package org.example.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("ЛАБОРАТОРНА РОБОТА № 6");
        System.out.println("ЛЯМБДА-ВИРАЗИ ТА ФУНКЦІОНАЛЬНІ ІНТЕРФЕЙСИ");
        System.out.println("ВАРІАНТ 25");
        System.out.println("====================================");

        // 1. Створення списку квитків
        List<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(1, "Концерт", 1200));
        tickets.add(new Ticket(2, "Театр", 25));
        tickets.add(new Ticket(3, "Футбол", 450));
        tickets.add(new Ticket(4, "Кіно", 18));
        tickets.add(new Ticket(5, "Фестиваль", 900));

        System.out.println("\n1. Початковий список квитків:");

        tickets.forEach(System.out::println);

        // 2. Використання реалізації інтерфейсу
        System.out.println("\n2. Виведення за допомогою класу:");

        Printer<Ticket> printer = new TicketPrinter();

        printer.print(tickets.get(0));

        // 3. Використання анонімного класу
        System.out.println("\n3. Використання анонімного класу:");

        Printer<Ticket> anonymousPrinter = new Printer<Ticket>() {
            @Override
            public void print(Ticket ticket) {
                System.out.println("Анонімний клас: " + ticket);
            }
        };

        anonymousPrinter.print(tickets.get(1));

        // 4. Використання лямбда-виразу
        System.out.println("\n4. Використання лямбда-виразу:");

        Printer<Ticket> lambdaPrinter =
                ticket -> System.out.println("Лямбда: " + ticket);

        lambdaPrinter.print(tickets.get(2));

        // 5. Використання Predicate
        System.out.println("\n5. Перевірка ціни квитків:");

        Predicate<Ticket> expensiveTicket =
                ticket -> ticket.getPrice() >= 500;

        tickets.stream()
                .filter(expensiveTicket)
                .forEach(System.out::println);

        // 6. Використання Function
        System.out.println("\n6. Отримання назв подій:");

        Function<Ticket, String> getEvent =
                Ticket::getEvent;

        tickets.forEach(ticket ->
                System.out.println(getEvent.apply(ticket)));

        // 7. Використання Consumer
        System.out.println("\n7. Виведення інформації:");

        Consumer<Ticket> showTicket =
                ticket -> System.out.println(
                        "Назва події: " + ticket.getEvent()
                                + ", ціна: " + ticket.getPrice() + " грн"
                );

        tickets.forEach(showTicket);

        // 8. Використання Supplier
        System.out.println("\n8. Створення нового списку:");

        Supplier<List<Ticket>> listSupplier = ArrayList::new;

        List<Ticket> newTickets = listSupplier.get();

        newTickets.addAll(tickets);

        System.out.println("Кількість квитків: " + newTickets.size());

        // 9. Сортування за ціною
        System.out.println("\n9. Сортування квитків за ціною:");

        tickets.sort(Comparator.comparingDouble(Ticket::getPrice));

        tickets.forEach(System.out::println);

        // 10. Видалення квитків дешевше 30 грн
        System.out.println("\n10. Видалення квитків дешевше 30 грн:");

        tickets.removeIf(ticket -> ticket.getPrice() < 30);

        tickets.forEach(System.out::println);

        System.out.println("\n====================================");
        System.out.println("ВИКОНАННЯ РОБОТИ ЗАВЕРШЕНО");
        System.out.println("====================================");
    }
}