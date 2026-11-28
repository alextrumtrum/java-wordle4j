package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import ru.yandex.practicum.exception.WordleInvalidInputException;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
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

    public boolean checkWord(String word) throws WordleInvalidInputException{
        printWriter.println("Проверяем слово...");
        if (!word.matches("[а-я]{5}")) {
          throw new WordleInvalidInputException(word);
        }

        boolean isPresent = words.contains(word);

        if (!isPresent){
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
