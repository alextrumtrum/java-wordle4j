package ru.yandex.practicum.exception;

public class EmptyDictionaryException extends WordleException {
    public EmptyDictionaryException() {
        super("Dictionary is Empty!");
    }
}
