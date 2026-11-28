package ru.yandex.practicum.exception;

public class WorldeTooMuchStepsException extends WordleException {
    public WorldeTooMuchStepsException(){
        super("Exception: Too much steps");
    }
}
