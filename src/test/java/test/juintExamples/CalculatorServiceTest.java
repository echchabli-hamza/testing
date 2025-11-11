package test.juintExamples;

import org.example.CalculatorService;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests unitaires du CalculatorService")
class CalculatorServiceTest {

    private CalculatorService calculator;

    @BeforeAll
    static void beforeAll() {
        System.out.println("== Démarrage de la suite de tests ==");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("== Fin de la suite de tests ==");
    }

    @BeforeEach
    void setUp() {
        calculator = new CalculatorService();
        System.out.println("-- Nouveau test démarré --");
    }

    @AfterEach
    void tearDown() {
        System.out.println("-- Test terminé --");
    }

    @Test
    @DisplayName("Addition simple")
    void testAddition() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void testSlowOperation() {



        assertThrows(InterruptedException.class, () -> calculator.slowOperation());
    }
    @Nested
    @DisplayName("Tests sur la division")
    class DivisionTests {

        @Test
        @DisplayName("Division normale")
        void testDivision() {
            assertEquals(2, calculator.divide(10, 5));
            System.out.println("Division normale");
        }

        @Test
        @DisplayName("Division par zéro")
        void testDivisionByZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> calculator.divide(5, 0),
                    "Doit lever une exception pour division par zéro");
        }

    }
}
