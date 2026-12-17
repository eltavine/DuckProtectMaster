package dev.duck.sample;

import dev.duck.model.BaseGreeting;

public final class JavaGreeting extends BaseGreeting {
    @Override public String text(int value) {
        return value > 0 ? "Hello from Java" : "Java fallback";
    }

    public static String render(int value) {
        BaseGreeting message = value > 0 ? new KotlinGreeting() : new JavaGreeting();
        return message.text(value);
    }
}
