package com.generation.controller.bl;

import com.generation.model.entities.Customer;
import com.generation.model.repositories.RepositoryCustomerSqlite;

import java.util.ArrayList;
import java.util.Scanner;

public class BusinessLogicCustomer {
    private RepositoryCustomerSqlite repo = new RepositoryCustomerSqlite();
    private Scanner sc = new Scanner(System.in);

    public void printCustomersByRevenue() {
        System.out.println("Dammi il fatturato minimo");
        long minRevenue = Long.parseLong(sc.nextLine());
        System.out.println("Dammi il fatturato massimo");
        long maxRevenue = Long.parseLong(sc.nextLine());

        ArrayList<Customer> prods = repo.readWhere("revenue BETWEEN " + minRevenue + " AND " + maxRevenue);
        if (prods.isEmpty())
            System.out.println("Non ho business per quel fatturato");
        else {
            System.out.println("Eccoti tutti i business del fatturato scelto:\n\n");
            for (Customer p : prods)
                System.out.println("Id " + p.getId() + " - " + p.getCustomerName());
        }
    }

    public void deleteCustomer() {
        printAllCustomers();
        System.out.println("Dammi id di quello da cancellare");
        Long id = Long.parseLong(sc.nextLine());
        repo.deleteById(id);
    }

    public void printAllCustomers() {
        System.out.println("Eccoti ogni business nel database:\n\n");
        for (Customer c : repo.readAll())
            System.out.println("Id " + c.getId() + " - " + c.getCustomerName());
    }

    public void createCustomer() {
        Customer c = new Customer();
        //NO NO NO ID

        System.out.println("Dammi nome");
        c.setCustomerName(sc.nextLine());
        System.out.println("Dammi indirizzo");
        c.setAddress(sc.nextLine());
        System.out.println("Dammi numero impiegati");
        c.setNumEmployees(Integer.parseInt(sc.nextLine()));
        System.out.println("Dammi fatturato");
        c.setRevenue(Long.parseLong(sc.nextLine()));
        System.out.println("Dammi lingua per le comunicazioni");
        c.setLanguage(sc.nextLine());
        System.out.println("Dammi mail di contatto");
        c.setMail(sc.nextLine());
        System.out.println("Dammi settore");
        c.setSector(sc.nextLine());

        repo.create(c);

        System.out.println("Creato nuovo customer nel database");
    }

    public void updateCustomer() {
        printAllCustomers();
        System.out.println("Dammi id di quello da modificare");
        Long id = Long.parseLong(sc.nextLine());
        Customer customer = repo.readById(id);

        if (customer == null) {
            System.out.println("Cliente non trovato!");
            return;
        }

        int choice;
        System.out.println("Scegli la proprietà da modificare (0 per uscire):");
        System.out.println("1 - Nome");
        System.out.println("2 - Indirizzo");
        System.out.println("3 - Numero impiegati");
        System.out.println("4 - Fatturato");
        System.out.println("5 - Lingua");
        System.out.println("6 - Email");
        System.out.println("7 - Settore");
        System.out.println("0 - Conferma modifiche");

        do {
            System.out.print("Scelta: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Nuovo nome:");
                    customer.setCustomerName(sc.nextLine());
                }
                case 2 -> {
                    System.out.println("Nuovo indirizzo:");
                    customer.setAddress(sc.nextLine());
                }
                case 3 -> {
                    System.out.println("Nuovo numero impiegati:");
                    customer.setNumEmployees(Integer.parseInt(sc.nextLine()));
                }
                case 4 -> {
                    System.out.println("Nuovo fatturato:");
                    customer.setRevenue(Long.parseLong(sc.nextLine()));
                }
                case 5 -> {
                    System.out.println("Nuova lingua:");
                    customer.setLanguage(sc.nextLine());
                }
                case 6 -> {
                    System.out.println("Nuova email:");
                    customer.setMail(sc.nextLine());
                }
                case 7 -> {
                    System.out.println("Nuovo settore:");
                    customer.setSector(sc.nextLine());
                }
                case 0 -> System.out.println("Modifiche completate");
                default -> System.out.println("Scelta non valida!");
            }

            if (choice != 0) {
                System.out.println("Modifica altro campo? (1-7) o 0 per confermare");
            }
        } while (choice != 0);

        repo.update(customer);
        System.out.println("Cliente aggiornato con successo!");
    }
}
