package se.jensen.simeon.dicegame;

import java.util.Random;

public class Dice {

    private int dice() {
        Random random = new Random();
        return random.nextInt(1, 7);
    }

    public int callDice() {
        return dice();
    }
}
