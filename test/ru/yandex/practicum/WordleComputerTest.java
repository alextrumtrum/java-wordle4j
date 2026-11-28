package ru.yandex.practicum;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.exception.WordleException;

public class WordleComputerTest {

    private PrintWriter printWriter;
    WordleDictionaryLoader wordleDictionaryLoader ;
    WordleDictionary dictionary;
    WordleGame wordleGame;

    public WordleComputerTest() throws IOException, WordleException {
        this.printWriter = new PrintWriter("wordl.log", StandardCharsets.UTF_8);
        this.wordleDictionaryLoader = new WordleDictionaryLoader(printWriter);
        this.dictionary = wordleDictionaryLoader.getDictionary();
        this.wordleGame = new WordleGame(dictionary, printWriter);
    }

    @Test
    public void getAdviceWithNoWordBeFirstWordFromDictionary() throws WordleException {

    }
}
