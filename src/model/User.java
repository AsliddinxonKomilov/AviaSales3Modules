package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class User {
    private UUID id;
    private String fullName;
    private double balance;
    private List<Flight> myTickets;

    public User(String fullName, double balance) {
        this.id = UUID.randomUUID();
        this.fullName = fullName;
        this.balance = balance;
        this.myTickets = new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Flight> getMyTickets() {
        return myTickets;
    }

    public void setMyTickets(List<Flight> myTickets) {
        this.myTickets = myTickets;
    }
}
