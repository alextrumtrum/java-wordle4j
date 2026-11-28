package ru.yandex.practicum;

import static ru.yandex.practicum.WordleGame.WORD_LENGTH;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ru.yandex.practicum.exception.EmptyDictionaryException;
import ru.yandex.practicum.exception.WordleException;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {

    private PrintWriter printWriter;

    public WordleDictionaryLoader(PrintWriter printWriter) {
        this.printWriter = printWriter;
    }

    public WordleDictionary getDictionary() throws IOException, WordleException {
        printWriter.println("Открываем словарь");
        List<String> dictionary = new ArrayList<>(4150);

        try (BufferedReader reader = Files.newBufferedReader(Path.of("words_ru.txt"), StandardCharsets.UTF_8)) {
            String word;
            while ((word = reader.readLine()) != null) {
                if (word.length() != WORD_LENGTH) {
                    continue;
                }
                dictionary.add(word.toLowerCase().replace("ё", "е"));
            }
        } catch (IOException e) {
            printWriter.println("Ошибка: " + e.getMessage());
            throw new IOException(e);
        }
        if (dictionary.isEmpty()) {
            throw new EmptyDictionaryException();
        }
        printWriter.println("Словарь готов");
        return new WordleDictionary(printWriter, dictionary);
    }
}
