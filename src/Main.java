import controller.MainController;

public class Main {
    public static void main(String[] args) {
        while (true) {
            MainController mainController = new MainController();
            mainController.start();
            mainController.fillBalance();
        }
    }
}
