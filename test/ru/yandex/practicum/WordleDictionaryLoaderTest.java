package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.exception.WordleException;

public class WordleDictionaryLoaderTest {

    private final PrintWriter printWriter = new PrintWriter(Writer.nullWriter());

    @Test
    public void getDictionary_whenFileExists_shouldLoadWordsCorrectly() throws IOException, WordleException {
        WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader("words_ru.txt", printWriter);
        WordleDictionary dictionary = wordleDictionaryLoader.getDictionary();

        assertEquals("аббат", dictionary.getWords().getFirst());
        assertEquals("ячата", dictionary.getWords().getLast());
    }

    @Test
    public void getDictionary_whenFileNotExists_shouldThrowException() {
        WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader("NotExistFile.txt", printWriter);

        assertThrows(IOException.class, wordleDictionaryLoader::getDictionary);
    }
}
