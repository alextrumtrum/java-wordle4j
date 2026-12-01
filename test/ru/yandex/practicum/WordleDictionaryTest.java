package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.PrintWriter;
import java.io.Writer;
import java.util.List;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.exception.WordleInvalidInputException;

public class WordleDictionaryTest {

    private final WordleDictionary wordleDictionary = new WordleDictionary(
        new PrintWriter(Writer.nullWriter()), List.of("слово", "топор", "слива", "ячата", "энзим", "эммер", "щерба")
    );

    @Test
    public void checkWord_whenWordIsPresent_returnTrue() throws WordleInvalidInputException {
        assertTrue(wordleDictionary.checkWord("слово"));
    }

    @Test
    public void checkWord_whenWordIsNotPresent_throwException() {
        assertThrows(WordleInvalidInputException.class, () -> wordleDictionary.checkWord("тестс"));
    }

    @Test
    public void checkWord_whenWordIsIncorrect_throwException() {
        assertThrows(WordleInvalidInputException.class, () -> wordleDictionary.checkWord("tests"));
    }
}
