import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;



public class Lifecycle {


    @BeforeAll
    static void beforeAll() {
        System.out.println("Start all tests");
    }



    @BeforeEach
    void beforeEach() {
        System.out.println("Start this test");
    }

    @AfterEach
    void afterEach() {
        System.out.println("End this test");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("End all tests");
    }
}
