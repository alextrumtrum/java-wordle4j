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

public class WordleDictionaryTest {

    private WordleGame wordleGame;

    @BeforeEach
    public void beforeEach() throws IOException, WordleException {

        PrintWriter printWriter = new PrintWriter(Writer.nullWriter());
        WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader(printWriter);
        WordleDictionary dictionary = wordleDictionaryLoader.getDictionary();
        wordleGame = new WordleGame("вихрь", dictionary, printWriter );
    }
    @Test
    public void checkAnswerWithSameWordsNeedPlus() throws WordleException {
        assertEquals("+++++", wordleGame.checkAnswer("вихрь"));
    }

    @Test
    public void checkAnswerWithDiffWordsNeedPlusMinusTop() throws WordleException {
        assertEquals("-^-++", wordleGame.checkAnswer("дверь"));
        assertNotEquals("+++++", wordleGame.checkAnswer("дебют"));
    }

    @Test
    void checkAnswerWithInvalidWordThrowsException() {
        assertThrows(WordleInvalidInputException.class,() -> wordleGame.checkAnswer("abcde"));
    }
}
