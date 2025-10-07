package Cards;

import java.util.Random;
import java.util.Scanner;

import static Main.Main.player;

public class EmotionalIntellectCard extends ActionCard {
    Scanner scanner = new Scanner(System.in);
    static String[] questions = {
            "напиши 3 речі за які ти вдячний(на) сьогодні",
            "напиши, що б ти запитав(ла) у 5-ти річного себе?",
            "напиши повідомлення (міні-лист) важливій людині",
            "напиши, що сьогодні змусило тебе посміхнутися",
            "напиши, що допомагає тобі відчувати спокій",
            "напиши, яку рису ти найбільше цінуєш у собі",
            "напиши, чого ти навчив(лася) за останній місяць",
            "напиши, що б ти хотів(ла) почути від когось сьогодні",
            "напиши, за що хочеш подякувати собі",
            "напиши, про що мрієш, але поки не наважуєшся сказати вголос"
    };
    static String[] answers = new String[10];
    public EmotionalIntellectCard() {
        super(questions, answers);
    }

    @Override
    public void playCard() {
        Random random = new Random();
        int randomNumber = random.nextInt(10); // рандомне питання

//        if (answers[randomNumber].isEmpty()) { // якщо уже є відповдь шукаєм інше питання
//            randomNumber = random.nextInt(4);
//        } else {
            System.out.println(questions[randomNumber]); // виводим у консоль дане питання
//        }

        String answer = scanner.nextLine();
        answers[randomNumber] = answer;
        System.out.println("дякую за твою відповідь, вона збереглась у серці твого аватара");
        System.out.println("також ти отримав +2 бали у твій емоційний ітелект 🩷");
        player.addEmotionalIntellect(points);
    }
}
