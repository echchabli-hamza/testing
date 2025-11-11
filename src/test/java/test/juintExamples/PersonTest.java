package test.juintExamples;

import org.example.Person;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void testPersonEquality() {
        Person p1 = new Person("Hamza", 25);
        Person p2 = new Person("Hamza", 25);
        Person p3 = new Person("Ali", 30);


        assertEquals(p1, p2);


        assertNotEquals(p1, p3);
    }
}
