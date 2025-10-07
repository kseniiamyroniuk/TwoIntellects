package Dice;

import Cards.EmotionalIntellectCard;
import Cards.LogicIntellectCard;

public interface DiceSide {
    void activate();
}

class HeartSide implements DiceSide {

    @Override
    public void activate() {
        System.out.println("🩷");
        System.out.println("серце активовано");

        EmotionalIntellectCard card = new EmotionalIntellectCard();
        card.playCard();

    }
}
class BrainSide implements DiceSide {
    @Override
    public void activate() {
        System.out.println("🧠");
        System.out.println("розум активовано");

        LogicIntellectCard card = new LogicIntellectCard();
        card.playCard();
    }
}
class EmergencySide implements DiceSide {
    @Override
    public void activate() {
        System.out.println("⚠️");
        System.out.println("небезпеку активовано");

        // play logic intelect card
    }
}
class PartySide implements DiceSide {
    @Override
    public void activate() {
        System.out.println("🎉");
        System.out.println("свято активовано");

        // play logic intelect card
    }
}


