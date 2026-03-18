import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class KataTest {
    Kata kata = new Kata();

    @Test
    void requirementOne() {
        String name = "Bob";

        String expected = "Hello, " + name;
        String actual = kata.greet(name);

        assertEquals(expected, actual);
    }

    @Test
    void requirementTwo() {
        String name = null;

        String expected = "Hello, my friend";
        String actual = kata.greet(name);

        assertEquals(expected, actual);

        String nameNotEqual = "Peter";
        String actualNotEqual = kata.greet(nameNotEqual);

        assertNotEquals(expected, actualNotEqual);
    }

    @Test
    void requirementThree() {
        String name = "JERRY";

        String expected = "HELLO " + name + "!";
        String actual = kata.greet(name);

        assertEquals(expected, actual);

        String nameNotEqual = "Jerry";
        String expectedNotEqual = "HELLO " + nameNotEqual + "!";

        assertNotEquals(expectedNotEqual, actual);
    }

    @Test
    void requirementFour() {
        String name1 = "Tom";
        String name2 = "Jerry";

        List<String> names = new ArrayList<>();
        names.add(name1);
        names.add(name2);

        String expected = "Hello, " + name1 + " and " + name2 + ".";
        String actual = kata.greet(names);

        assertEquals(expected, actual);

        String expectedNotEqual = "Hello, " + name1;

        assertNotEquals(expectedNotEqual, actual);
    }

    @Test
    void requirementFive() {
        String name1 = "Mette F";
        String name2 = "Lars R";
        String name3 = "Alex V";
        String name4 = "Trols P";
        String name5 = "Lars B";

        List<String> names = new ArrayList<>();
        names.add(name1); names.add(name2);
        names.add(name3); names.add(name4);
        names.add(name5);

        String expected = "Hello, " + name1 + ", " + name2 + ", " + name3 + ", " + name4 + " and " + name5 + ".";
        String actual = kata.greet(names);

        assertEquals(expected, actual);

        String expectedNotEqual1 = "Hello, " + name1 + ", " + name2 + ", " + name3 + ", " + name4 + ", " + name5;

        assertNotEquals(expectedNotEqual1, actual);

        String expectedNotEqual2 = "Hello, " + name1 + "and " + name2 + "and " + name3 + "and " + name4 + "and " + name5;
        assertNotEquals(expectedNotEqual2, actual);
    }

    @Test
    void requirementSix() {
        String name1 = "METTE F";
        String name2 = "LARS R";
        String name3 = "Alex V";
        String name4 = "TROLS P";
        String name5 = "Lars B";

        List<String> names = new ArrayList<>();
        names.add(name1); names.add(name2);
        names.add(name3); names.add(name4);
        names.add(name5);

        String expected = "Hello, " + name3 + " and " + name5 + ". AND HELLO " + name1 + ", " + name2 + " AND " + name4 + "!";
        String actual = kata.greet(names);

        assertEquals(expected, actual);

        String expectedNotEqual1 = "Hello, " + name1 + ", " + name2 + ", " + name3 + ", " + name4 + ", " + name5;

        assertNotEquals(expectedNotEqual1, actual);

        String expectedNotEqual2 = "Hello, " + name1 + "and " + name2 + "and " + name3 + "and " + name4 + "and " + name5;
        assertNotEquals(expectedNotEqual2, actual);
    }
}