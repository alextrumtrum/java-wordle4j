package ru.yandex.practicum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Pattern;

public class WordleComputer {

    private static final List<Character> alphabet = "абвгдежзийклмнопрстуфхцчшщъыьэюя"
        .chars()
        .mapToObj(c -> (char) c)
        .toList();

    public static String getAdvice(Map<String, String> wordAnswer, WordleDictionary dictionary) {
        List<Character> falseList = new ArrayList<>();
        List<Letter> trueList = new ArrayList<>();
        checkLetter(wordAnswer, falseList, trueList);
        List<String> words = dictionary.getWords();

        if (falseList.isEmpty() && trueList.isEmpty()) {
            return dictionary.getRandomWordFromDictionary();
        }

        ArrayList<Character> characters = new ArrayList<>(alphabet);
        characters.removeAll(falseList);

        List<List<Character>> listList = new ArrayList<>(5);
        for (int i = 0; i < 5; i++) {
            listList.add(new ArrayList<>(characters));
        }

        List<String> doubleLettersWords = new ArrayList<>();

        Iterator<String> iterator = words.iterator();
        while (iterator.hasNext()) {
            String next = iterator.next();
            if (!isContainLetters(next, trueList)) {
                iterator.remove();
                continue;
            }
            excludeLetters(listList, trueList);
            if (next.matches(getPattern(listList))) {
                if (!isUniqueLetters(next)) {
                    doubleLettersWords.add(next);
                    continue;
                }
                return next;
            }
        }
        if (doubleLettersWords.isEmpty()) {
            throw new NoSuchElementException("Нет подходящего слова");
        } else {
            return doubleLettersWords.getFirst();
        }
    }

    private static String getPattern(List<List<Character>> listList) {
        StringBuilder sb = new StringBuilder();

        for (List<Character> list : listList) {
            sb.append('[');
            list.forEach(sb::append);
            sb.append(']');
        }
        return sb.toString();
    }

    private static boolean isUniqueLetters(String str) {
        return str.chars().distinct().count() == str.length();
    }

    private static void excludeLetters(List<List<Character>> listList, List<Letter> trueList) {
        for (Letter letter : trueList) {
            int truePosition = letter.getTruePosition();
            if (truePosition != -1) {
                listList.get(truePosition).clear();
                listList.get(truePosition).add(letter.getLetter());
            }
            for (int i = 0; i < letter.length; i++) {
                listList.get(letter.getFalsePositions()[i]).remove((Character) letter.getLetter());
            }

        }
    }

    private static boolean isContainLetters(String word, List<Letter> trueList) {
        boolean contain = true;
        for (Letter l : trueList) {
            if (!word.contains(String.valueOf(l.getLetter()))) {
                contain = false;
                break;
            }
        }
        return contain;
    }

    private static void checkLetter(Map<String, String> map, List<Character> falseSet, List<Letter> letters) {
        for (Entry<String, String> entry : map.entrySet()) {
            for (int i = 0; i < 5; i++) {
                char charredAnswer = entry.getValue().charAt(i);
                char charredWord = entry.getKey().charAt(i);
                Letter letter;
                switch (charredAnswer) {
                    case '-':
                        falseSet.add(charredWord);
                        break;
                    case '^':
                        letter = getLetter(letters, charredWord);
                        letter.addFalsePosition(i);
                        break;
                    case '+':
                        letter = getLetter(letters, charredWord);
                        letter.setTruePosition(i);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknow symbol in answer");
                }

            }
        }
    }

    private static Letter getLetter(List<Letter> letters, char charredWord) {
        return letters.stream().filter(l -> l.equalsCharacter(charredWord)).findFirst()
            .orElseGet(() -> {
                Letter letter1 = new Letter(charredWord);
                letters.add(letter1);
                return letter1;
            });
    }

    /**
     * Класс который содержит в себе букву, верную позицию и неверные позиции.
     */
    private static class Letter {

        private final char letter;
        private int truePosition = -1;
        private final int[] falsePositions = {-1, -1, -1, -1};
        private int length = 0;


        public Letter(char letter) {
            this.letter = letter;
        }

        public void addFalsePosition(int i) {
            falsePositions[length] = i;
            length++;
        }

        public char getLetter() {
            return letter;
        }

        public int getTruePosition() {
            return truePosition;
        }

        public int[] getFalsePositions() {
            return falsePositions;
        }

        public int getLength() {
            return length;
        }

        public void setTruePosition(int truePosition) {
            this.truePosition = truePosition;
        }

        public boolean equalsCharacter(char c) {
            return letter == c;
        }
    }
}
