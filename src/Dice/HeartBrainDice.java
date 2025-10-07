package Dice;

import java.util.Random;

public class HeartBrainDice {
    Random random = new Random();
    public DiceSide rollDice() {
        int randomNumber = random.nextInt(4);
        return switch (randomNumber) {
            case 0 -> new HeartSide();
            case 1 -> new BrainSide();
            case 2 -> new EmergencySide();
            case 3 -> new PartySide();
            default -> rollDice();
        };

    }


}

