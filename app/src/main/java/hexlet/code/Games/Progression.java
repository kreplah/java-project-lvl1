package hexlet.code.Games;

import hexlet.code.Engine;

public class Progression {

    public static void start() {
        var rules = "What number is missing in the progression?";
        Engine.run(rules, Progression.generateRoundData());
    }

    public static String[] makeProgression(int start, int step, int length) {
        var currentElement = 0;
        String[] numberArray = new String[length];
        for (var i = 0; i < length; i++) {
            currentElement = start + i * step;
            numberArray[i] = String.valueOf(currentElement);
        }
        return numberArray;
    }

    public static String[][] generateRoundData() {
        // количество раундов
        var count = 3;
        // один раунд сстоит из пары вопрос-ответ
        var round = 2;
        String[][] rounds = new String[count][round];
        for (var i = 0; i < count; i++) {
            var minCountNumber = 5;
            // случайное количество чисел в последовательности, от 5 до 10 включительно
            var length = (int) (Math.random() * 6) + minCountNumber;
            // считаем шаг прогрессии
            var stepProgression = (int) (Math.random() * 10) + 1;
            // случайная точка отсчета
            var startProgression = (int) (Math.random() * 10) + 1;

            String[] progression = makeProgression(startProgression, stepProgression, length);

            var hideNumberIndex = (int) (Math.random() * progression.length);
            var hideNumber = progression[hideNumberIndex];
            progression[hideNumberIndex] = "..";
            String questionProgression = String.join(" ", progression);
            // заполнение массива элементами вида [вопрос, правильный ответ]
            rounds[i][0] = questionProgression;
            rounds[i][1] = hideNumber;
        }
        return rounds;
    }
}
