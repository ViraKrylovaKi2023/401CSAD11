package ua.lpnu.hello;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Юніт-тести для App. */
public class AppTest {

    @Test
    public void BasicAddition() {
        assertEquals(5, App.add(2, 3));
        assertEquals(0, App.add(-4, 4));
        assertEquals(-7, App.add(-3, -4));
    }

    @Test
    public void Greeting() {
        assertEquals("Hello, World!", App.greeting());
    }
}
