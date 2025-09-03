package com.generation.model.repositories;

import com.generation.model.entities.Customer;
import database.SqliteDatabase;
import database.VirtualTable;

import java.util.ArrayList;

public class RepositoryCustomerSqlite {

    //si fa passare la connessione verso db
    private final SqliteDatabase db = SqliteDatabase.getInstance();
    //readById
    //readAll
    //readWhere
    //create
    //update
    //delete
    //deleteById

    public ArrayList<Customer> readAll() {
        ArrayList<Customer> res = new ArrayList<>();

        VirtualTable v = db.executeSelect("SELECT * FROM customer");
        //convertirli in oggetti Customer
        while (v.hasRow()) {
            res.add(convertRowToObject(v));
            v.nextRow();
        }
        return res;
    }

    /**
     * Converte una singola riga della virtual table in un oggetto Customer
     */
    private Customer convertRowToObject(VirtualTable v) {
        Customer c = new Customer();
        c.setId(v.readAsLong("id"));
        c.setCustomerName(v.readAsString("customer_name"));
        c.setAddress(v.readAsString("address"));
        c.setNumEmployees(v.readAsInt("num_employees"));
        c.setRevenue(v.readAsLong("revenue"));
        c.setLanguage(v.readAsString("lang"));
        c.setMail(v.readAsString("mail"));
        c.setSector(v.readAsString("sector"));

        return c;
    }

    public ArrayList<Customer> readWhere(String condition) {
        ArrayList<Customer> res = new ArrayList<>();

        VirtualTable v = db.executeSelect("SELECT * FROM customer WHERE " + condition);
        //convertirli in oggetti Customer
        while (v.hasRow()) {
            res.add(convertRowToObject(v));
            v.nextRow();
        }
        return res;
    }

    public Customer readById(Long id) {

        VirtualTable v = db.executeSelect("SELECT * FROM customer WHERE id=" + id);
        if (v.hasRow())
            return convertRowToObject(v);
        else
            return null;
    }

    public void create(Customer p) {
        String query = "INSERT INTO customer (id, customer_name, address, num_employees, revenue, lang, mail, sector) " +
                "VALUES (NULL, '[customer_name]', '[address]', [num_employees], [revenue], '[lang]', '[mail]', '[sector]')";

        query = query
                .replace("[customer_name]", p.getCustomerName())
                .replace("[address]", p.getAddress())
                .replace("[num_employees]", p.getNumEmployees() + "")
                .replace("[revenue]", p.getRevenue() + "")
                .replace("[lang]", p.getLanguage())
                .replace("[mail]", p.getMail())
                .replace("[sector]", p.getSector());

        db.executeOthers(query);
    }

    public void update(Customer c) {
        //TODO: Aggiornare
        String query = """
                UPDATE
                    customer
                SET
                    customer_name='[customer_name]',
                    address='[address]',
                    num_employees=[num_employees],
                    revenue=[revenue],
                    lang='[lang]',
                    mail='[mail]',
                    sector='[sector]'
                WHERE
                    id=
                """ + c.getId();

        query = query
                .replace("[customer_name]", c.getCustomerName())
                .replace("[address]", c.getAddress())
                .replace("[num_employees]", c.getNumEmployees() + "")
                .replace("[revenue]", c.getRevenue() + "")
                .replace("[lang]", c.getLanguage())
                .replace("[mail]", c.getMail())
                .replace("[sector]", c.getSector());

        db.executeOthers(query);
    }

    public void delete(Customer p) {
        deleteById(p.getId());
    }

    public void deleteById(Long id) {
        String query = "DELETE FROM customer WHERE id=" + id;

        db.executeOthers(query);
    }
}
