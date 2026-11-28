package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import ru.yandex.practicum.exception.WordleException;
import ru.yandex.practicum.exception.WordleInvalidInputException;
import ru.yandex.practicum.exception.WorldeTooMuchStepsException;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {

    public static final int MAX_STEPS = 6;
    public static final int WORD_LENGTH = 5;

    private String answer;

    private int steps;

    private WordleDictionary dictionary;

    private PrintWriter printWriter;

    private Map<String, String> wordAnswer;


    public WordleGame(String answer, WordleDictionary dictionary, PrintWriter printWriter) {
        this.answer = answer;
        this.steps = 0;
        this.dictionary = dictionary;
        this.printWriter = printWriter;
        this.wordAnswer = new HashMap<>();
        printWriter.println("Создана игра. Загаданное слово: " + answer);
    }

    public WordleGame(WordleDictionary dictionary, PrintWriter printWriter) {
        this.answer = dictionary.getRandomWordFromDictionary();
        this.steps = 0;
        this.dictionary = dictionary;
        this.printWriter = printWriter;
        this.wordAnswer = new HashMap<>();
        printWriter.println("Создана игра. Загаданное слово: " + answer);
    }

    public String checkAnswer(String word) throws WordleException {
        if (steps >= MAX_STEPS) {
            throw new WorldeTooMuchStepsException();
        }
        printWriter.println("Проверяем ответ...");
        if (!dictionary.checkWord(word)) { //если бы не нужно было "упражнение" с исключениями, то так бы и обрабатывали
            printWriter.println("Ответ некорректен");//из-за исключений сюда не зайдем
            throw new WordleInvalidInputException(word);
        }
        printWriter.println("Ответ корректен...");
        steps++;

        String checked;
        if (answer.equals(word)) {
            checked = "+++++";
        } else {
            checked = compareWords(answer, word);
        }

        wordAnswer.put(word, checked);

        return checked;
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
