package dev.duck.model;

public abstract class BaseGreeting {
    public abstract String text(int value);

    public static String describe(boolean available) {
        return available ? "Model ready" : "Model not ready";
    }
}
