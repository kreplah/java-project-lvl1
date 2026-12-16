package hexlet.code.Games;

import hexlet.code.Engine;

public class Prime {

    public static void start() {
        var rules = "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
        Engine.run(rules, Prime.generateRoundData());
    }

    public static String[][] generateRoundData() {
        // рандомное число
        var number = 0;
        // количество раундов
        var count = 3;
        // один раунд сстоит из пары вопрос-ответ
        var round = 2;
        String answer = "";
        String question = "";
        String[][] rounds = new String[count][round];

        for (var i = 0; i < count; i++) {
            number = (int) (Math.random() * 100) + 1;
            question = String.valueOf(number);
            // заполнение массива элементами вида [вопрос, правильный ответ]
            rounds[i][0] = question;
            rounds[i][1] = isPrime(number) ? "yes" : "no";
        }
        return rounds;
    }

    public static boolean isPrime(int number) {
        boolean answer = false;
        if (number == 2) {
            answer = true;
        } else if (number < 2) {
            answer = false;
        } else {
            for (var j = 2; j <= Math.sqrt(number); j++) {
                if (number % j == 0) {
                    answer = false;
                    // если нашли делитель - уходим
                    break;
                } else {
                    answer = true;
                }
            }
        }
        return answer;
    }
}
