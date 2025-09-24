package se.jensen.simeon.dicegame;

import java.util.Scanner;


public class Game {

    public void game(Scanner scanner) {
        Dice gameDice = new Dice();
        Player playerOne = new Player();
        Player playerTwo = new Player();

        //Spelare 1
        while (true) {
            try {
                System.out.println("Vem är spelare 1?");
                System.out.print("Ange förnamn: ");
                String fn1 = scanner.nextLine();
                playerOne.setFirstName(fn1);

                System.out.print("Ange efternamn: ");
                String ln1 = scanner.nextLine();
                playerOne.setLastName(ln1);

                System.out.println();
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + " Du måste skriva något!");
            }
        }


        //Spelare 2
        while (true) {
            try {
                System.out.println("Vem är spelare 2?");
                System.out.print("Ange förnamn: ");
                String fn2 = scanner.nextLine();
                playerTwo.setFirstName(fn2);

                System.out.print("Ange efternamn: ");
                String ln2 = scanner.nextLine();
                playerTwo.setLastName(ln2);

                System.out.println();
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + " Du måste skriva något!");
            }
        }

        /*=========================
        Spelet börjar här
        ==========================*/

        //Första kastet - Spelare 1
        System.out.println("Tack! Spelare 1 börjar.");
        System.out.println("För att kasta tärningen skriv: KASTA");
        String userInput = scanner.nextLine();
        userInput = userInput.toUpperCase();

        if (userInput.equals("KASTA")) {
            int rolledNumber = gameDice.callDice();
            playerOne.addToScore(rolledNumber);
            System.out.println("Du slog en: " + rolledNumber);
        } else {
            System.out.println("Fel: skriv KASTA för att kasta tärningen.");
        }


        //Andra kastet - Spelare 1
        System.out.print("Ditt andra kast: ");
        userInput = scanner.nextLine();
        userInput = userInput.toUpperCase();

        if (userInput.equals("KASTA")) {
            int rolledNumber = gameDice.callDice();
            playerOne.addToScore(rolledNumber);
            System.out.println("Du slog en: " + rolledNumber);
        } else {
            System.out.println("Fel: skriv KASTA för att kasta tärningen.");
        }


        System.out.println("Spelare 1 fick totalt: " + playerOne.score());
        System.out.println();

        //Första kastet - Spelare 2
        System.out.println("Tack! Då var det spelare 2s tur.");
        System.out.println("För att kasta tärningen skriv: KASTA");
        userInput = scanner.nextLine();
        userInput = userInput.toUpperCase();


        if (userInput.equals("KASTA")) {
            int rolledNumber = gameDice.callDice();
            playerTwo.addToScore(rolledNumber);
            System.out.println("Du slog en: " + rolledNumber);
        } else {
            System.out.println("Fel: skriv KASTA för att kasta tärningen.");
        }


        //Andra kastet - Spelare 2
        System.out.print("Ditt andra kast: ");
        userInput = scanner.nextLine();
        userInput = userInput.toUpperCase();

        if (userInput.equals("KASTA")) {
            int rolledNumber = gameDice.callDice();
            playerTwo.addToScore(rolledNumber);
            System.out.println("Du slog en: " + rolledNumber);
        } else {
            System.out.println("Fel: skriv KASTA för att kasta tärningen.");
        }


        System.out.println("Spelare 2 fick totalt: " + playerTwo.score());
        System.out.println();

        //Skriv vem som vann!
        if (playerOne.score() > playerTwo.score()) {
            System.out.println(playerOne.getFullName() + " vinner med: " + playerOne.score() + " poäng!");
        } else if (playerTwo.score() > playerOne.score()) {
            System.out.println(playerTwo.getFullName() + " vinner med: " + playerTwo.score() + " poäng!");
        } else {
            System.out.println(playerOne.getFullName() + " och " + playerTwo.getFullName() + " har lika många poäng, det blev oavgjort.");
        }

        System.out.println();

    }
}
