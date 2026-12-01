package ru.yandex.practicum.exception;

public class WordleInvalidInputException extends WordleException {

    public WordleInvalidInputException(String word) {
        super(String.format("Ввод некорректный: %s", word));
    }
}
