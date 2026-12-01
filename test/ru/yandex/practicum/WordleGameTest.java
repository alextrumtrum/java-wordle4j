package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.exception.WordleException;
import ru.yandex.practicum.exception.WordleInvalidInputException;
import ru.yandex.practicum.exception.WordleTooMuchStepsException;

public class WordleGameTest {

    private WordleGame wordleGame;

    @BeforeEach
    public void beforeEach() throws IOException, WordleException {
        PrintWriter printWriter = new PrintWriter(Writer.nullWriter());
        WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader(printWriter);
        WordleDictionary dictionary = wordleDictionaryLoader.getDictionary();
        wordleGame = new WordleGame("вихрь", dictionary, printWriter);
    }

    @Test
    public void checkAnswer_whenWordEquals_shouldReturnAllPluses() throws WordleException {
        assertEquals("+++++", wordleGame.checkAnswer("вихрь"));
    }

    @Test
    public void checkAnswer_whenWordDiffers_shouldReturnCorrectHints() throws WordleException {
        assertEquals("-^-++", wordleGame.checkAnswer("дверь"));
        assertNotEquals("+++++", wordleGame.checkAnswer("дебют"));
    }

    @Test
    public void checkAnswer_whenWordIsInvalid_shouldThrowException() {
        assertThrows(WordleInvalidInputException.class, () -> wordleGame.checkAnswer("abcde"));
    }

    @Test
    public void checkAnswer_sevenMove_shouldThrowException() throws WordleException {
        for (int i = 0; i < 6; i++) {
            wordleGame.checkAnswer("дебют");
        }
        assertThrows(WordleTooMuchStepsException.class, () -> wordleGame.checkAnswer("дебют"));
    }
}
