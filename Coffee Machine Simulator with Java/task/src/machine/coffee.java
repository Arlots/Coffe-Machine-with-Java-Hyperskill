package machine;

import java.util.Scanner;

public class coffee {
    //cost of making an espresso
    static int espressoWater = 250;
    static int espressoBeans = 16;
    static int espressoCost = 4;

    //cost of making a latte
    static int latteWater = 350;
    static int latteMilk = 75;
    static int latteBeans = 20;
    static int latteCost = 7;

    //cost of making a cappuccino
    static int cappuccinoWater = 200;
    static int cappuccinoMilk = 100;
    static int cappuccinoBeans = 12;
    static int cappuccinoCost = 6;

    public static String inventory() {
        return "The coffee machine has:" +
                "\n" + CoffeeMachine.waterHeld + " ml of water" +
                "\n" + CoffeeMachine.milkHeld + " ml of milk" +
                "\n" + CoffeeMachine.beansHeld + " g of coffee beans" +
                "\n" + CoffeeMachine.cupsHeld + " disposable cups" +
                "\n$" + CoffeeMachine.moneyHeld + " of money" + "\n";
    }

    static Scanner scanner = new Scanner(System.in);
    static String action;

}
