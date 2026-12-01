package ru.yandex.practicum.exception;

public class WordleTooMuchStepsException extends WordleException {

    public WordleTooMuchStepsException() {
        super("Exception: Too many steps");
    }
}
