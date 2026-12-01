package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import ru.yandex.practicum.exception.WordleInvalidInputException;

public class WordleDictionary {

    private final PrintWriter printWriter;

    private final List<String> words;

    public WordleDictionary(PrintWriter printWriter, List<String> words) {
        this.printWriter = printWriter;
        this.words = words;
    }

    public String getRandomWordFromDictionary() {
        return words.get(ThreadLocalRandom.current().nextInt(words.size()));
    }

    public boolean checkWord(String word) throws WordleInvalidInputException {
        printWriter.printf("Проверяем слово: %s%n", word);
        if (!word.matches("[а-я]{5}")) {
            throw new WordleInvalidInputException(word);
        }

        boolean isPresent = words.contains(word);

        if (!isPresent) {
            printWriter.println("Слово не найдено");
            throw new WordleInvalidInputException(word);
        }

        printWriter.println("Слово найдено");
        return true;
    }

    public List<String> getWords() {
        return words;
    }
}
