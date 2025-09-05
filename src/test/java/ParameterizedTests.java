import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ParameterizedTests {
    @ParameterizedTest
    @ValueSource(strings = {"admin", "user", "guest"})
    void testLogin(String role) {
        assertTrue(role.equals("admin") || role.equals("user") || role.equals("guest"));
    }
}
