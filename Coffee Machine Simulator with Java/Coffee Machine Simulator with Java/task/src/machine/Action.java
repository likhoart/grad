package machine;

import java.util.Scanner;

public class Action {

    private int water = 400;
    private int milk = 540;
    private int beans = 120;
    private int cups = 9;
    private int money = 550;

    private int cupsUsed = 0;
    private boolean needsCleaning = false;

    private final CoffeeType espresso = new CoffeeType(250, 0, 16, 4);
    private final CoffeeType latte = new CoffeeType(350, 75, 20, 7);
    private final CoffeeType cappuccino = new CoffeeType(200, 100, 12, 6);

    public void buy(Scanner scanner) {
        if (needsCleaning) {
            System.out.println("I need cleaning!");
            return;
        }

        System.out.println(
                "What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
        String choice = scanner.next();

        if (choice.equals("back")) {
            return;
        }

        CoffeeType selected;
        switch (choice) {
            case "1":
                selected = espresso;
                break;
            case "2":
                selected = latte;
                break;
            case "3":
                selected = cappuccino;
                break;
            default:
                return;
        }

        if (!hasResources(selected)) {
            return;
        }

        makeCoffee(selected);
    }

    public boolean hasResources(CoffeeType coffee) {
        if (water < coffee.water) {
            System.out.println("Sorry, not enough water!");
            return false;
        }
        if (milk < coffee.milk) {
            System.out.println("Sorry, not enough milk!");
            return false;
        }
        if (beans < coffee.beans) {
            System.out.println("Sorry, not enough coffee beans!");
            return false;
        }
        if (cups < 1) {
            System.out.println("Sorry, not enough disposable cups!");
            return false;
        }
        return true;
    }

    public void makeCoffee(CoffeeType coffee) {
        System.out.println("I have enough resources, making you a coffee!");
        water -= coffee.water;
        milk -= coffee.milk;
        beans -= coffee.beans;
        cups--;
        money += coffee.price;

        cupsUsed++;
        if (cupsUsed == 10) {
            needsCleaning = true;
        }
    }

    public void fill(Scanner scanner) {
        System.out.println("Write how many ml of water you want to add:");
        water += scanner.nextInt();

        System.out.println("Write how many ml of milk you want to add:");
        milk += scanner.nextInt();

        System.out.println("Write how many grams of coffee beans you want to add:");
        beans += scanner.nextInt();

        System.out.println("Write how many disposable cups you want to add:");
        cups += scanner.nextInt();
    }

    public void take() {
        System.out.println("I gave you $" + money);
        money = 0;
    }

    public void clean() {
        cupsUsed = 0;
        needsCleaning = false;
        System.out.println("I have been cleaned!");
    }

    public void printState() {
        System.out.println("The coffee machine has:");
        System.out.println(water + " ml of water");
        System.out.println(milk + " ml of milk");
        System.out.println(beans + " g of coffee beans");
        System.out.println(cups + " disposable cups");
        System.out.println("$" + money + " of money");
    }

}
