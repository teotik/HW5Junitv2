import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParallelClass {
    @Test
    @Order(1)
    void parallelTest() {
        assertTrue(true);
    }
    @Test
    @Order(2)
    void parallelTest2() {
        assertEquals(5, 5);
    }


    @Test
    @Order(3)
    void parallelTest3() {
        assertNotNull();
    }

    private String assertNotNull() {
        return null;
    }

}
