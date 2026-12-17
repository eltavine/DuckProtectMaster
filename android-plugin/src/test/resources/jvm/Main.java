package example;
import java.lang.annotation.*;
public final class Main {
    @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.PARAMETER)
    public @interface Tag {}
    public static String greet(int n, @Tag String text) {
        return n > 0 ? "Hello " + text : "not ready";
    }
    public static void main(String[] args) throws Exception {
        if (!"Hello world".equals(greet(1, "world"))) throw new AssertionError();
        if (Main.class.getDeclaredMethod("greet", int.class, String.class).getParameterAnnotations()[1].length != 1) throw new AssertionError();
        if (new Worker().work(42) != 84) throw new AssertionError();
        System.out.println("PASS");
    }
}
final class Worker { int work(int n) { return n * 2; } }
