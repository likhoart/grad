package machine;

import java.util.Scanner;

public class CoffeeMachine {

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        Action act = new Action();

        while (running) {
            System.out.println("Write action (buy, fill, take, remaining, clean, exit): ");
            String action = scanner.next();

            switch (action) {
                case "buy":
                    act.buy(scanner);
                    break;
                case "fill":
                    act.fill(scanner);
                    break;
                case "take":
                    act.take();
                    break;
                case "remaining":
                    act.printState();
                    break;
                case "clean":
                    act.clean();
                    break;
                case "exit":
                    running = false;
                    break;
            }
        }
    }
}
