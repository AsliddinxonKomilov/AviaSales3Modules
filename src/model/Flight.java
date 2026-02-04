package model;
import java.util.UUID;

public class Flight {
    private UUID id;
    private String fromCity;
    private String toCity;
    private String date;
    private double price;
    private int availableSeats;

    public Flight(String fromCity, String toCity, String date, double price, int availableSeats) {
        this.id = UUID.randomUUID();
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.date = date;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFromCity() {
        return fromCity;
    }

    public void setFromCity(String fromCity) {
        this.fromCity = fromCity;
    }

    public String getToCity() {
        return toCity;
    }

    public void setToCity(String toCity) {
        this.toCity = toCity;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}
