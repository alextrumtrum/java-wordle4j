package ru.yandex.practicum;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import ru.yandex.practicum.exception.WordleException;

/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {

    public static void main(String[] args) {

        try (PrintWriter printWriter = new PrintWriter("wordl.log", StandardCharsets.UTF_8); Scanner scanner = new Scanner(System.in)) {
            try {
                WordleDictionaryLoader wordleDictionaryLoader = new WordleDictionaryLoader(printWriter);
                WordleDictionary dictionary = wordleDictionaryLoader.getDictionary();
                WordleGame wordleGame = new WordleGame(dictionary, printWriter);

                System.out.println(wordleGame.getAnswer());
                String checked1 =null;
                do {
                    String advice = WordleComputer.getAdvice(wordleGame.getWordAnswer(), dictionary);
                    System.out.println(advice);
                    checked1 = wordleGame.checkAnswer(advice);
                } while (!"+++++".equals(checked1));
                int step = 0;
               /* System.out.println("Угадайте слово");
                while(step < 6) {

                    String word = scanner.nextLine();
                    String checked = wordleGame.checkAnswer(word);
                    if("+++++".equals(checked)){
                        System.out.println("Вы отгадали!! Ходов " + step);
                        break;
                    } else {

                        System.out.println(checked);
                    }
                    step++;
                }
                */System.out.println("Вы не отгадали, слово было: " + wordleGame.getAnswer());

            } catch (WordleException e) {
                throw new RuntimeException(e);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
