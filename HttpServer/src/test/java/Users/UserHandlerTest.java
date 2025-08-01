package Users;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserHandlerTest {
    @Test
    void testJsonContainsIdKey() throws Exception {
        List<UserData> users = Arrays.asList(
                new UserData(1, "Anjali"),
                new UserData(2, "Harsha")
        );
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(users);
        assertTrue(json.contains("\"id\""), "JSON should contain 'id' key");
    }
}
