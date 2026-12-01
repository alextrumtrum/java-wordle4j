package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import ru.yandex.practicum.exception.WordleInvalidInputException;
import ru.yandex.practicum.exception.WordleTooMuchStepsException;

public class WordleGame {

    public static final int MAX_STEPS = 6;
    public static final int WORD_LENGTH = 5;

    private final String answer;

    private int steps;

    private final WordleDictionary dictionary;

    private final PrintWriter printWriter;

    private final Map<String, String> wordAnswer;

    public WordleGame(String answer, WordleDictionary dictionary, PrintWriter printWriter) {
        this.answer = answer;
        this.steps = 0;
        this.dictionary = dictionary;
        this.printWriter = printWriter;
        this.wordAnswer = new HashMap<>();
        printWriter.println("Создана игра. Загаданное слово: " + answer);
    }

    public WordleGame(WordleDictionary dictionary, PrintWriter printWriter) {
        this(dictionary.getRandomWordFromDictionary(), dictionary, printWriter);
    }

    public String checkAnswer(String word) throws WordleTooMuchStepsException, WordleInvalidInputException {
        if (steps >= MAX_STEPS) {
            throw new WordleTooMuchStepsException();
        }
        printWriter.println("Проверяем ответ...");
        String result;
        if (answer.equals(word)) {
            result = "+++++";
        } else {
            dictionary.checkWord(word);
            result = compareWords(answer, word);
            wordAnswer.put(word, result);
        }

        steps++;
        return result;
    }

    public boolean canMakeMove() {
        return steps < MAX_STEPS;
    }

    public int getSteps() {
        return steps;
    }

    public String getAnswer() {
        return answer;
    }

    public Map<String, String> getWordAnswer() {
        return wordAnswer;
    }

    private String compareWords(String answer, String words) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (answer.charAt(i) == words.charAt(i)) {
                sb.append("+");
            } else if (answer.indexOf(words.charAt(i)) >= 0) {
                sb.append("^");
            } else {
                sb.append("-");
            }
        }
        return sb.toString();
    }
}
