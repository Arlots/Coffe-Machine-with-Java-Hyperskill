package machine;

import java.util.Scanner;

import static machine.coffee.scanner;

public class machine {
    public static void readAction() {
        //read a string input
        coffee.action = scanner.nextLine();
    }

    public static void buyCoffee() {
        Scanner buy = new Scanner(System.in);
        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino:");
        int choice = buy.nextInt();
        if (choice == 1) {
            if ((coffee.espressoWater <= CoffeeMachine.waterHeld)
                    && (coffee.espressoBeans <= CoffeeMachine.beansHeld) && (CoffeeMachine.cupsHeld > 0)) {
                System.out.println("I have enough resources, making you a coffe!\n");
                CoffeeMachine.cupsMade++;
                CoffeeMachine.waterHeld -= coffee.espressoWater;
                CoffeeMachine.beansHeld -= coffee.espressoBeans;
                CoffeeMachine.moneyHeld += coffee.espressoCost;
                CoffeeMachine.cupsHeld -= 1;
            } else {
                if (CoffeeMachine.waterHeld < coffee.espressoWater) {
                    System.out.println("Sorry, not enough water!\n");
                } else if (CoffeeMachine.beansHeld < coffee.espressoBeans) {
                    System.out.println("Sorry, not enough beans!\n");
                } else if (CoffeeMachine.cupsHeld < 1) {
                    System.out.println("Sorry, not enough cups!\n");
                }

            }

        } else if (choice == 2) {
            if ((coffee.latteWater <= CoffeeMachine.waterHeld)
                    && (coffee.latteBeans <= CoffeeMachine.beansHeld)
                    && (coffee.latteMilk <= CoffeeMachine.milkHeld)
                    && (CoffeeMachine.cupsHeld > 0)) {
                System.out.println("I have enough resources, making you a coffe!\n");
                CoffeeMachine.cupsMade++;
                CoffeeMachine.waterHeld -= coffee.latteWater;
                CoffeeMachine.beansHeld -= coffee.latteBeans;
                CoffeeMachine. milkHeld -= coffee.latteMilk;
                CoffeeMachine. moneyHeld += coffee.latteCost;
                CoffeeMachine.cupsHeld -= 1;
            } else {
                if (CoffeeMachine.waterHeld < coffee.latteWater) {
                    System.out.println("Sorry, not enough water!\n");
                } else if (CoffeeMachine.beansHeld < coffee.latteBeans) {
                    System.out.println("Sorry, not enough beans!\n");
                } else if (CoffeeMachine.milkHeld < coffee.latteMilk) {
                    System.out.println("Sorry, not enough milk!\n");
                } else if (CoffeeMachine.cupsHeld < 1) {
                    System.out.println("Sorry, not enough cups!\n");
                }

            }
        } else if (choice == 3) {
            if ((coffee.cappuccinoWater <= CoffeeMachine.waterHeld)
                    && (coffee.cappuccinoBeans <= CoffeeMachine.beansHeld)
                    && (coffee.cappuccinoMilk <= CoffeeMachine.milkHeld)
                    && (CoffeeMachine.cupsHeld > 0)) {
                System.out.println("I have enough resources, making you a coffe!\n");
                CoffeeMachine.cupsMade++;
                CoffeeMachine.waterHeld -= coffee.cappuccinoWater;
                CoffeeMachine.beansHeld -= coffee.cappuccinoBeans;
                CoffeeMachine.milkHeld -= coffee.cappuccinoMilk;
                CoffeeMachine.moneyHeld += coffee.cappuccinoCost;
                CoffeeMachine.cupsHeld -= 1;
            } else {
                if (CoffeeMachine.waterHeld < coffee.cappuccinoWater) {
                    System.out.println("Sorry, not enough water!\n");
                } else if (CoffeeMachine.beansHeld < coffee.cappuccinoBeans) {
                    System.out.println("Sorry, not enough beans!\n");
                } else if (CoffeeMachine.milkHeld < coffee.cappuccinoMilk) {
                    System.out.println("Sorry, not enough milk!\n");
                } else if (CoffeeMachine.cupsHeld < 1) {
                    System.out.println("Sorry, not enough cups!\n");
                }

            }
        }
    }

    public static void fillMachine () {
        Scanner filler = new Scanner(System.in);
        System.out.println("Write how many ml of water you want to add:");
        int fillWater = filler.nextInt();
        System.out.println("Write how many ml of milk you want to add:");
        int fillMilk = filler.nextInt();
        System.out.println("Write how many grams of coffee beans you want to add:");
        int fillBeans = filler.nextInt();
        System.out.println("Write how many disposable cups you want to add:");
        int fillCups = filler.nextInt();

        CoffeeMachine.waterHeld += fillWater;
        CoffeeMachine.milkHeld += fillMilk;
        CoffeeMachine.beansHeld += fillBeans;
        CoffeeMachine.cupsHeld += fillCups;
    }

    public static void takeMoney () {
        int moneyTaken = CoffeeMachine.moneyHeld;
        CoffeeMachine.moneyHeld = 0;

        System.out.println("I gave you $" + moneyTaken + "\n");
    }

}
