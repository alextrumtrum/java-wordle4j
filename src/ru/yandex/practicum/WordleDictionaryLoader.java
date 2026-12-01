package ru.yandex.practicum;

import static ru.yandex.practicum.WordleGame.WORD_LENGTH;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import ru.yandex.practicum.exception.EmptyDictionaryException;

public class WordleDictionaryLoader {

    private final String file;

    private final PrintWriter printWriter;

    public WordleDictionaryLoader(String file, PrintWriter printWriter) {
        this.file = file;
        this.printWriter = printWriter;
    }

    public WordleDictionaryLoader(PrintWriter printWriter) {
        this("words_ru.txt", printWriter);
    }

    public WordleDictionary getDictionary() throws IOException, EmptyDictionaryException {
        printWriter.println("Открываем словарь");
        List<String> dictionary = new ArrayList<>(4150);

        try (BufferedReader reader = Files.newBufferedReader(Path.of(file), StandardCharsets.UTF_8)) {
            String word;
            while ((word = reader.readLine()) != null) {
                if (word.length() != WORD_LENGTH) {
                    continue;
                }
                dictionary.add(word.toLowerCase().replace("ё", "е"));
            }
        }
        if (dictionary.isEmpty()) {
            throw new EmptyDictionaryException();
        }
        printWriter.println("Словарь готов");
        return new WordleDictionary(printWriter, dictionary);
    }
}
