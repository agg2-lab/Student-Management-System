import users.Admin;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the Admin class.
 * 
 * @author Adam Haney
 */
public class AdminTest {
    private Admin admin;

    @org.junit.Before
    public void setUp() {
        admin = new Admin("001", "Test Admin", "testadmin", "password");
    }

    @Test
    public void testAdminCreation() {
        assertNotNull(admin);
        assertEquals("001", admin.getId());
        assertEquals("Test Admin", admin.getName());
        assertEquals("testadmin", admin.getUsername());
        assertEquals("password", admin.getPassword());
    }

    @Test
    public void testLogin() {
        assertTrue(admin.login("testadmin", "password"));
        assertFalse(admin.login("wronguser", "password"));
        assertFalse(admin.login("testadmin", "wrongpass"));
    }
}

