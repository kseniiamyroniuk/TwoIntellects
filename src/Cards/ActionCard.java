package Cards;

public abstract class ActionCard {
    int points; // package-protected
    private String[] questions;
    private String[] answers;

    public ActionCard(String[] questions, String[] answers) {
        this.points = 2;
        this.questions = questions;
        this.answers = answers;
    }


    public abstract void playCard();

}






