package Player;

import java.util.Random;

public class Player {


    private int emotionalIntellect;
    private int logicalIntellect;
    Random random = new Random();
    public Player() {
        this.emotionalIntellect = random.nextInt(6);
        this.logicalIntellect = random.nextInt(6);
    }

    public void addEmotionalIntellect(int emotionalIntellect) {
        this.emotionalIntellect += emotionalIntellect;
    }
    public void addLogicalIntellect(int logicalIntellect) {
        this.logicalIntellect += logicalIntellect;
    }
}
