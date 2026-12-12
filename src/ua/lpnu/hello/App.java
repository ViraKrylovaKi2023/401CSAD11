package ua.lpnu.hello;

/**
 * Мінімальний кросплатформний застосунок Hello World.
 * Лабораторна робота №1, АПКС, варіант 11 (Java + Maven + JUnit).
 */
public final class App {

    private App() {
    }

    /** Повертає текст привітання. */
    public static String greeting() {
        return "Hello, World!";
    }

    /** Тестова функція: сума двох цілих чисел. */
    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(greeting());
        System.out.println("2 + 3 = " + add(2, 3));
    }
}
