package ru.yandex.practicum;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import ru.yandex.practicum.exception.WordleException;
import ru.yandex.practicum.exception.WordleInvalidInputException;

public class Wordle {

    public static void main(String[] args) {
        try (PrintWriter log = new PrintWriter("wordle.log", StandardCharsets.UTF_8)) {
            try {
                runGame(log);
            } catch (Exception e) {
                e.printStackTrace(log);
                System.err.println("Игра завершена. Подробности в файле wordle.log.");
            }
        } catch (IOException e) {
            System.err.println("Не удалось открыть wordle.log: " + e.getMessage());
        }
    }

    private static void runGame(PrintWriter printWriter) throws IOException, WordleException {
        WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader(printWriter);
        WordleDictionary dictionary = wordleDictionaryLoader.getDictionary();
        WordleGame wordleGame = new WordleGame(dictionary, printWriter);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean isUnknown = true;
            System.out.println("\t\tУгадайте слово");
            while (wordleGame.canMakeMove()) {
                try {
                    System.out.println("Введите слово: ");
                    String word = scanner.nextLine().toLowerCase().replace("ё", "е");
                    if (word.isBlank()) {
                        word = WordleComputer.getAdvice(wordleGame.getWordAnswer(), dictionary);
                        System.out.println(word);
                    }
                    String checked = wordleGame.checkAnswer(word);
                    printWriter.printf("Шаг %d. %s%n", wordleGame.getSteps(), word);
                    System.out.println(checked);
                    if ("+++++".equals(checked)) {

                        System.out.printf("Вы отгадали!! Слово: %s Ходов %d%n", wordleGame.getAnswer(),
                            wordleGame.getSteps());
                        isUnknown = false;
                        break;
                    }
                } catch (WordleInvalidInputException e) {
                    printWriter.println(e.getMessage());
                    System.out.println(e.getMessage());
                }
            }

            if (isUnknown) {
                System.out.println("Вы не отгадали, слово было: " + wordleGame.getAnswer());
            }

        }
    }

}
