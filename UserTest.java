import users.User;
import users.Student;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Unit tests for the User class.
 * Tests are done through the Student subclass since User is abstract.
 * 
 * @author Adam Haney
 */
public class UserTest {
    private Student student;

    @org.junit.Before
    public void setUp() {
        student = new Student("001", "Test Student", "testuser", "password", 
                             new ArrayList<>(), new HashMap<>());
    }

    @Test
    public void testLogin_CorrectCredentials() {
        assertTrue(student.login("testuser", "password"));
    }

    @Test
    public void testLogin_WrongUsername() {
        assertFalse(student.login("wronguser", "password"));
    }

    @Test
    public void testLogin_WrongPassword() {
        assertFalse(student.login("testuser", "wrongpass"));
    }

    @Test
    public void testGetId() {
        assertEquals("001", student.getId());
    }

    @Test
    public void testGetName() {
        assertEquals("Test Student", student.getName());
    }

    @Test
    public void testGetUsername() {
        assertEquals("testuser", student.getUsername());
    }

    @Test
    public void testGetPassword() {
        assertEquals("password", student.getPassword());
    }
}

