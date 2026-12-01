package ru.yandex.practicum;

import static ru.yandex.practicum.WordleGame.WORD_LENGTH;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;

public class WordleComputer {

    private static final List<Character> ALPHABET = "абвгдежзийклмнопрстуфхцчшщъыьэюя"
        .chars()
        .mapToObj(c -> (char) c)
        .toList();

    public static String getAdvice(Map<String, String> wordAnswer, WordleDictionary dictionary) {
        List<Character> excludedLetters = new ArrayList<>();
        List<Letter> knownLetters = new ArrayList<>();
        checkLetter(wordAnswer, excludedLetters, knownLetters);
        List<String> words = dictionary.getWords();

        if (excludedLetters.isEmpty() && knownLetters.isEmpty()) {
            String word;
            do {
                word = dictionary.getRandomWordFromDictionary();
            } while (!isUniqueLetters(word));
            return word;
        }

        ArrayList<Character> characters = new ArrayList<>(ALPHABET);
        characters.removeAll(excludedLetters);

        List<List<Character>> allowedLettersByPosition = new ArrayList<>(WORD_LENGTH);
        for (int i = 0; i < WORD_LENGTH; i++) {
            allowedLettersByPosition.add(new ArrayList<>(characters));
        }

        List<String> wordsWithRepeatedLetters = new ArrayList<>();
        excludeLetters(allowedLettersByPosition, knownLetters);
        Pattern pattern = Pattern.compile(getPattern(allowedLettersByPosition));
        for (String candidate : words) {
            if (!isContainLetters(candidate, knownLetters)) {
                continue;
            }

            if (pattern.matcher(candidate).matches()) {
                if (!isUniqueLetters(candidate)) {
                    wordsWithRepeatedLetters.add(candidate);
                    continue;
                }
                return candidate;
            }
        }
        if (wordsWithRepeatedLetters.isEmpty()) {
            throw new NoSuchElementException("Нет подходящего слова");
        } else {
            return wordsWithRepeatedLetters.getFirst();
        }
    }

    private static String getPattern(List<List<Character>> allowedLettersByPosition) {
        StringBuilder sb = new StringBuilder();

        for (List<Character> list : allowedLettersByPosition) {
            sb.append('[');
            list.forEach(sb::append);
            sb.append(']');
        }
        return sb.toString();
    }

    private static boolean isUniqueLetters(String str) {
        return str.chars().distinct().count() == str.length();
    }

    private static void excludeLetters(List<List<Character>> allowedLettersByPosition, List<Letter> knownLetters) {
        for (Letter letter : knownLetters) {
            if (!letter.truePosition.isEmpty()) {
                for (Integer i : letter.truePosition) {
                    allowedLettersByPosition.get(i).clear();
                    allowedLettersByPosition.get(i).add(letter.letter);
                }
            }

            for (Integer i : letter.excludedPositions) {
                allowedLettersByPosition.get(i).remove((Character) letter.letter);
            }
        }
    }

    private static boolean isContainLetters(String word, List<Letter> knownLetters) {
        boolean contain = true;
        for (Letter knownLetter : knownLetters) {
            if (!word.contains(String.valueOf(knownLetter.letter))) {
                contain = false;
                break;
            }
        }
        return contain;
    }

    private static void checkLetter(Map<String, String> map, List<Character> excludedLetters, List<Letter> letters) {
        for (Entry<String, String> entry : map.entrySet()) {
            for (int i = 0; i < WORD_LENGTH; i++) {
                char hintSymbol = entry.getValue().charAt(i);
                char guessedLetter = entry.getKey().charAt(i);
                Letter letter;
                switch (hintSymbol) {
                    case '-':
                        excludedLetters.add(guessedLetter);
                        break;
                    case '^':
                        letter = getLetterOrAddNew(letters, guessedLetter);
                        letter.addFalsePosition(i);
                        break;
                    case '+':
                        letter = getLetterOrAddNew(letters, guessedLetter);
                        letter.addTruePosition(i);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown symbol in answer");
                }
            }
        }
    }

    private static Letter getLetterOrAddNew(List<Letter> letters, char guessedLetters) {
        return letters.stream().filter(l -> l.letter == guessedLetters).findFirst()
            .orElseGet(() -> {
                Letter newLetter = new Letter(guessedLetters);
                letters.add(newLetter);
                return newLetter;
            });
    }

    /**
     * Хранит известные и исключённые позиции буквы
     */
    private static class Letter {

        private final char letter;
        private final Set<Integer> truePosition;
        private final Set<Integer> excludedPositions;

        public Letter(char letter) {
            this.letter = letter;
            this.truePosition = new HashSet<>();
            this.excludedPositions = new HashSet<>();
        }

        public void addFalsePosition(int i) {
            excludedPositions.add(i);
        }

        public void addTruePosition(int i) {
            truePosition.add(i);
        }
    }
}
