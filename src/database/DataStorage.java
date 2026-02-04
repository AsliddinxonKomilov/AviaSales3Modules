package database;

import model.Flight;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class DataStorage {
    public static List<User> users = new ArrayList<>();
    public static List<Flight> flights = new ArrayList<>();

    static {
        flights.add(new Flight("Tashkent","Istanbul","2026-01-22",220.0,12));
        flights.add(new Flight("Tashkent","New-York","2026-01-11",720.0,44));
        flights.add(new Flight("Tashkent","Tokio","2026-01-17",430.0,29));
        flights.add(new Flight("Tashkent","Sydney","2026-01-17",1100.0,29));

        users.add(new User("Asliddinxon Komilov",1000));
    }
}
