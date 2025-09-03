package com.generation.controller;

import com.generation.controller.bl.BusinessLogicCustomer;
import database.SqliteDatabase;

import java.util.Scanner;

public class Executable {
    public static void main(String[] args) {
        // Inizializza database, BusinessLogic e scanner
        SqliteDatabase.initializeSinglenton("db.sqlite");
        BusinessLogicCustomer cbl = new BusinessLogicCustomer();
        Scanner sc = new Scanner(System.in);

        String cmd;
        help();
        do {
            System.out.println("Inserisci comando");
            cmd = sc.nextLine()
                    .toLowerCase();

            switch (cmd) {
                case "printall" -> cbl.printAllCustomers();
                case "printrevenue" -> cbl.printCustomersByRevenue();
                case "delete" -> cbl.deleteCustomer();
                case "create" -> cbl.createCustomer();
                case "update" -> cbl.updateCustomer();
                case "help" -> help();
                case "quit" -> System.out.println("ARRIVEDERCI");
                default -> System.out.println("Comando non valido");
            }

        } while (!cmd.equals("quit"));
    }

    private static void help() {
        System.out.println("Lista comandi disponibili:");
        System.out.println("  printall      -> Stampa tutti i clienti");
        System.out.println("  printrevenue  -> Stampa clienti per fatturato");
        System.out.println("  delete        -> Elimina un cliente");
        System.out.println("  create        -> Crea un nuovo cliente");
        System.out.println("  update        -> Aggiorna un cliente");
        System.out.println("  help          -> Mostra questo elenco di comandi");
        System.out.println("  quit          -> Esci dal programma");
    }
}