package es.uah.matcomp.mp.e1.ejerciciosclases.b.CustomerAccount;

public class Account {
    int id;
    es.uah.matcomp.mp.e1.ejerciciosclases.b.CustomerAccount.Customer customer; //para que por si acaso no coja el Customer del 2.4 en vez del 2.5
    double balance = 0.0;

    public Account(int id, Customer customer, double balance) {
        this.id = id;
        this.customer = customer;
        this.balance = balance;
    }

    public Account(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String toString() {
        return customer +" balance=$"+String.format("%.2f",balance); //para que me imprima el balance como String con 2 decimales
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public Account deposit (double amount) {
        balance += amount;
        return this;
    }

    public Account withdraw (double amount) {
        if (balance >= amount) {
            balance -= amount;
        }
        else {
            System.out.println("amount withdrew exceeds the current balance!");
        }
        return this;
    }
}
