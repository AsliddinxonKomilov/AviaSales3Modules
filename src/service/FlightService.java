package service;

import database.DataStorage;
import model.Flight;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class FlightService {
    public List<Flight> searchFlights(String from, String to) {
        List<Flight> foundFlights = new ArrayList<>();

        for (Flight flight : DataStorage.flights) {
            if (flight.getFromCity().trim().equalsIgnoreCase(from.trim())) {
                foundFlights.add(flight);
            }
        }
        return foundFlights;
    }


    public boolean buyTicket(User user,Flight flight){
        if (user.getBalance() >= flight.getPrice() && flight.getAvailableSeats() > 0){
            user.setBalance(user.getBalance() - flight.getPrice());
            flight.setAvailableSeats(flight.getAvailableSeats() - 1);
            user.getMyTickets().add(flight);
            return true;
        }
        return false;
    }
    public boolean addMoney(User user,double amount){
        if (amount > 0){
            user.setBalance(user.getBalance() + amount);
            return true;
        }
        return false;
    }
}
