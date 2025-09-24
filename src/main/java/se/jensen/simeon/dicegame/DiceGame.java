package se.jensen.simeon.dicegame;

import java.util.Scanner;

public class DiceGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        menu.menu(scanner);

        scanner.close();

    }
}
