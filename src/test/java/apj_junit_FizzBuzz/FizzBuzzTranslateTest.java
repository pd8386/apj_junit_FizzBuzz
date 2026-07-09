package apj_junit_FizzBuzz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTranslateTest {

    @Test
    void testFizz() {
        assertEquals("Fizz",
                FizzBuzzTranslate.translate(3));
    }

    @Test
    void testBuzz() {
        assertEquals("Buzz",
                FizzBuzzTranslate.translate(5));
    }

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz",
                FizzBuzzTranslate.translate(15));
    }

    @Test
    void testNumber() {
        assertEquals("7",
                FizzBuzzTranslate.translate(7));
    }
}