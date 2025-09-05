import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class lifecycle {


    @BeforeAll
    static void beforeAll() {
        System.out.println("Start");
    }


    @Test
    @BeforeEach
    void beforeEach() {
        assertEquals(4,4);
    }
    @Test
    @AfterEach
    void afterEach() {
        assertNotNull(BeforeAll.class, "start");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("End");
    }
}
