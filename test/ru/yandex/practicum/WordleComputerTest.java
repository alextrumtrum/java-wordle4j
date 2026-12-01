package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class WordleComputerTest {

    private final PrintWriter log = new PrintWriter(Writer.nullWriter());

    @Test
    void getAdvice_shortDictionary_firstAdviceContainsFiveDifferentLetters() {
        List<String> words = List.of("касса", "ветка", "спорт");
        WordleDictionary dictionary = new WordleDictionary(log, words);

        String advice = WordleComputer.getAdvice(Map.of(), dictionary);

        assertTrue(words.contains(advice));
        assertEquals(5L, advice.chars().distinct().count());
    }

    @Test
    void getAdvice_shortDictionary_adviceMatchesPreviousHintAndPreservesDictionary() {
        List<String> originalWords = List.of("топор", "слово", "слива");
        WordleDictionary dictionary = new WordleDictionary(log, new ArrayList<>(originalWords));

        String advice = WordleComputer.getAdvice(Map.of("слово", "++-+-"), dictionary);

        assertEquals("слива", advice);
        assertEquals(originalWords, dictionary.getWords());
    }
}
