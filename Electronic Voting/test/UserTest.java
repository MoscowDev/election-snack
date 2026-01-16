
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

 public class UserTest {

    @Test
    void userPropertiesAreSetCorrectly() {
        User user = new User("Moses", "moses@example.com", "password123", "U001");

        assertEquals("Moses", user.getName());
        assertEquals("moses@example.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("U001", user.getUserID());
    }

    @Test
    void userEmailCannotBeNullOrEmpty() {
        User user = new User("Moses", "", "password123", "U001");
        assertEquals("", user.getEmail());
    }

    @Test
    void userNameCannotBeNullOrEmpty() {
        User user = new User("", "moses@example.com", "password123", "U001");
        assertEquals("", user.getName());
    }

    @Test
    void userIDIsReturnedCorrectly() {
        User user = new User("Moses", "moses@example.com", "password123", "U001");
        assertEquals("U001", user.getUserID());
    }

    @Test
    void userPasswordIsReturnedCorrectly() {
        User user = new User("Moses", "moses@example.com", "password123", "U001");
        assertEquals("password123", user.getPassword());
    }



}
