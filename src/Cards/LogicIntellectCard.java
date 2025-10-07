package Cards;

import java.util.Random;
import java.util.Scanner;

import static Main.Main.player;

public class LogicIntellectCard extends ActionCard {
    Scanner scanner = new Scanner(System.in);
    static String[] questions = {
            "вогонь може існувати в космосі",
            "фобія довгих слів має найдовшу назву",
            "найважчий орган людини - мозок",
            "національна тварина Шотландії - єдиноріг",
            "кальмари мають 3 серця",
            "У Стародавньому Єгипті троянду використовували для бальзамування мумій",
            "можливість комбінацій у шахах більша за кількість атомів У Всесвіті",
            "автомобілі з бензиновим двигуном були винайдені раніше електромобілів",
            "запорозька Січ мала одну з перших у світі демократичних систем правління",
            "кава - найпопулярніший напій у світі"
    };
    static String[] answers = {
            "-",
            "+",
            "-",
            "+",
            "+",
            "-",
            "+",
            "-",
            "+",
            "-"
    };

    static String[] explanations = {
            "вогонь не може існувати у космосі, бо там немає кисню",
            "ця фобія має назву - Гіппопотомонстросескіпедалофобія",
            "насправді це шкіра. печінка на другому місці по вазі",
            "цей міфічний символ уособлює чистоту, силу та незалежність",
            "так, два для зябрового кровообігу й одне для загального",
            "насправді використовували лаванду",
            "можливо понад 10⁴³⁰ комбінацій",
            "1830 - винайдення електромобіль, 1885 - авто з бензинним двигуном",
            "козаки обирали отамана шляхом відкритого голосування",
            "вода - найпопулярніший, а чай посідає друге місце"
    };
    public LogicIntellectCard() {
        super(questions, answers);
    }

    @Override
    public void playCard() {
        Random random = new Random();
        int randomNumber = random.nextInt(10); // рандомне питання

        System.out.println(questions[randomNumber]); // виводим у консоль дане питання

        System.out.print("У відповідб пишіть + якщо правда та - якщо брехня: ");
        String answer = scanner.nextLine();
        if(answer.toLowerCase().equals(answers[randomNumber])) {
            System.out.println(explanations[randomNumber]);
            System.out.println("відповідь правильна! я тебе щиро вітаю");
            System.out.println("також ти отримав +2 бали у твій логічний ітелект 🧠");
            player.addLogicalIntellect(points);
        } else {
            System.out.println("""
                    дякую за твою відповідь, вона, на жаль, не є правильна.
                    але нові знання залишиться у розумі твого аватара""");
            System.out.println(explanations[randomNumber]);
        }

    }
}

