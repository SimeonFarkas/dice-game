package se.jensen.simeon.dicegame;

import java.util.Scanner;


public class Menu {

    public void menu(Scanner scanner) {
        boolean gameRunning = true;
        Game playGame = new Game();

        while (gameRunning) {
            System.out.println("VÄLKOMMEN TILL DICE GAME!");
            System.out.println("För att spela, skriv: PLAY");
            System.out.println("För att avsluta spelet, skriv: QUIT");

            try {
                String userInput = scanner.nextLine();

                //Kasta ifall inmatningen är tom
                if (userInput == null || userInput.trim().isEmpty()) {
                    throw new IllegalArgumentException("Du måste skriva något!");
                }

                userInput = userInput.toUpperCase();

                if (userInput.equals("PLAY")) {
                    playGame.game(scanner);
                } else if (userInput.equals("QUIT")) {
                    gameRunning = false;
                } else {
                    System.out.println("Tyvärr angav du varken PLAY eller QUIT, försök igen.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Fel: " + e.getMessage());
                System.out.println("Försök igen!");
            }
        }
    }
}
