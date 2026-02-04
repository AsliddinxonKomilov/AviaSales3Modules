package controller;

import database.DataStorage;
import model.Flight;
import model.User;
import service.FlightService;

import java.util.List;
import java.util.Scanner;

public class MainController {
    private FlightService flightService = new FlightService();
    private Scanner scanner = new Scanner(System.in);
    User user = DataStorage.users.get(0);
    public void start() {
        System.out.println("Avia chipta tizimiga hush kelibsiz!");
        System.out.println("Balansingiz : " + user.getBalance() + "$");
        System.out.print("Qayerdan: ");
        String from = scanner.nextLine();
        System.out.print("Qayerga: ");
        String to = scanner.nextLine();

        List<Flight> foundFlights = flightService.searchFlights(from, to);

        if (foundFlights.isEmpty()) {
            System.out.println("Afsus, bunday reyslar topilmadi!");
        } else {
            for (int i = 0; i < foundFlights.size(); i++) {
                Flight f = foundFlights.get(i);
                System.out.println(i + ") " + f.getFromCity() + " -> " + f.getToCity() + " | Narxi: " + f.getPrice());
            }

            System.out.print("Sotib olmoqchi bo'lgan reys raqamini kiriting: ");
            int index = scanner.nextInt();

            if (index >= 0 && index < foundFlights.size()) {
                Flight selectedFlight = foundFlights.get(index);



                boolean result = flightService.buyTicket(user, selectedFlight);

                if (result) {
                    System.out.println("Muvaffaqiyatli sotib olindi!");
                    System.out.println("Qolgan balansingiz: " + user.getBalance());
                } else {
                    System.out.println("Xatolik: Pul yetarli emas!");
                }
            }

        }
    }
    public void fillBalance(){
        System.out.println("""
                1 - Balansni to'ldirish
                2 - Chiqish
                """);
        int command = scanner.nextInt();
        if (command == 2){
            return;
        }
        System.out.println("Qancha pul qo'shmoqchisiz: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        User currentUser = DataStorage.users.get(0);
        boolean isDone = flightService.addMoney(currentUser,amount);
        if (isDone){
            System.out.println("Muvaffaqiyatli! Yangi balans: " + currentUser.getBalance());
        }else {
            System.out.println("Xatolik! Siz manfiy summa kirtidingiz");
        }
    }
}
