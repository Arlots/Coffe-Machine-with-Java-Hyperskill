package machine;

import java.util.Scanner;

import static machine.coffee.scanner;


public class CoffeeMachine {
    // declare variables that will have class scope
    static int moneyHeld = 550; // dollars
    static int waterHeld = 400; //ml
    static int milkHeld = 540; //ml
    static int beansHeld = 120; // g
    static int cupsHeld = 9; // disposable cups
    static int cupsMade = 0;

    public static void main(String[] args) {
        System.out.println("Write action (buy, fill, take, remaining, exit):");
        while (scanner.hasNextLine()) {
            machine.readAction();
            if ((cupsMade == 10) && (!coffee.action.equals("clean"))){
                System.out.println("I need cleaning!\n");
                System.out.println("\n Write action (buy, fill, take, clean, remaining, exit):");
            } else if ((cupsMade == 10) && (coffee.action.equals("clean"))) {
                cupsMade = 0;
                System.out.println("I have been cleaned!");
                System.out.println("\n Write action (buy, fill, take, clean, remaining, exit):");
            } //if cups == 10, "I need cleaning!"
            // if "buy", ask the user what type of coffee
            if (coffee.action.equals(("exit"))) {
                System.exit(0);
            } else if (coffee.action.equals("buy")) {
                machine.buyCoffee();
                System.out.println(coffee.inventory());
                System.out.println("Write action (buy, fill, take, remaining, exit): ");
            } else if (coffee.action.equals("fill")) {
                machine.fillMachine();
                System.out.println(coffee.inventory());
                System.out.println("Write action (buy, fill, take, remaining, exit): ");
            } else if (coffee.action.equals("take")) {
                machine.takeMoney();
                System.out.println(coffee.inventory());
                System.out.println("Write action (buy, fill, take, remaining, exit): ");
            } else if (coffee.action.equals("remaining")) {
                System.out.println(coffee.inventory());
            }
        }
    }


    }




