import users.Professor;
import courses.Course;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.util.List;

/**
 * Unit tests for the Professor class.
 * 
 * @author Adam Haney
 */
public class ProfessorTest {
    private Professor professor;
    private Course course1;
    private Course course2;

    @Before
    public void setUp() {
        professor = new Professor("001", "Test Professor", "testprof", "password");
        course1 = new Course("CIT590", "Programming Languages", "Test Professor", 
                            "MW", "16:30", "18:00", 110);
        course2 = new Course("CIT591", "Software Development", "Test Professor", 
                            "MW", "12:00", "13:30", 120);
    }

    @Test
    public void testGetCourses() {
        List<Course> courses = professor.getCourses();
        assertNotNull(courses);
        assertEquals(0, courses.size());
    }

    @Test
    public void testAddCourse() {
        professor.addCourse(course1);
        assertTrue(professor.teachesCourse(course1));
        assertEquals(1, professor.getCourses().size());
    }

    @Test
    public void testAddCourse_Duplicate() {
        professor.addCourse(course1);
        professor.addCourse(course1);
        assertEquals(1, professor.getCourses().size());
    }

    @Test
    public void testAddCourse_Null() {
        professor.addCourse(null);
        assertEquals(0, professor.getCourses().size());
    }

    @Test
    public void testRemoveCourse() {
        professor.addCourse(course1);
        professor.removeCourse(course1);
        assertFalse(professor.teachesCourse(course1));
    }

    @Test
    public void testTeachesCourse() {
        assertFalse(professor.teachesCourse(course1));
        professor.addCourse(course1);
        assertTrue(professor.teachesCourse(course1));
    }

    @Test
    public void testGetAllStudentIds() {
        professor.addCourse(course1);
        course1.addStudent("001");
        course1.addStudent("002");
        
        List<String> studentIds = professor.getAllStudentIds();
        assertEquals(2, studentIds.size());
        assertTrue(studentIds.contains("001"));
        assertTrue(studentIds.contains("002"));
    }

    @Test
    public void testGetAllStudentIds_MultipleCourses() {
        professor.addCourse(course1);
        professor.addCourse(course2);
        course1.addStudent("001");
        course2.addStudent("002");
        
        List<String> studentIds = professor.getAllStudentIds();
        assertEquals(2, studentIds.size());
    }

    @Test
    public void testGetStudentIdsForCourse() {
        professor.addCourse(course1);
        course1.addStudent("001");
        course1.addStudent("002");
        
        List<String> studentIds = professor.getStudentIdsForCourse(course1);
        assertEquals(2, studentIds.size());
        assertTrue(studentIds.contains("001"));
        assertTrue(studentIds.contains("002"));
    }

    @Test
    public void testGetStudentIdsForCourse_NotTeaching() {
        List<String> studentIds = professor.getStudentIdsForCourse(course1);
        assertEquals(0, studentIds.size());
    }
}

