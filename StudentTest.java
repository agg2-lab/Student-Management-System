import users.Student;
import courses.Course;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Unit tests for the Student class.
 * 
 * @author Adam Haney
 */
public class StudentTest {
    private Student student;
    private Course course1;
    private Course course2;
    private Course course3;

    @Before
    public void setUp() {
        student = new Student("001", "Test Student", "testuser", "password", 
                             new ArrayList<>(), new HashMap<>());
        course1 = new Course("CIT590", "Programming Languages", "Brandon L Krakowsky", 
                            "MW", "16:30", "18:00", 110);
        course2 = new Course("CIT591", "Software Development", "Arvind Bhusnurmath", 
                            "MW", "12:00", "13:30", 120);
        course3 = new Course("CIT592", "Math Foundations", "Clayton Greenberg", 
                            "TR", "10:00", "11:00", 72);
    }

    @Test
    public void testGetCourses() {
        List<Course> courses = student.getCourses();
        assertNotNull(courses);
        assertEquals(0, courses.size());
    }

    @Test
    public void testGetGrades() {
        Map<Course, String> grades = student.getGrades();
        assertNotNull(grades);
        assertEquals(0, grades.size());
    }

    @Test
    public void testAddCourse() {
        assertTrue(student.addCourse(course1));
        assertTrue(student.isEnrolledIn(course1));
        assertTrue(course1.isStudentEnrolled("001"));
    }

    @Test
    public void testAddCourse_Null() {
        assertFalse(student.addCourse(null));
    }

    @Test
    public void testAddCourse_Duplicate() {
        student.addCourse(course1);
        assertFalse(student.addCourse(course1));
    }

    @Test
    public void testAddCourse_TimeConflict() {
        student.addCourse(course1);
        Course conflictCourse = new Course("CIT593", "Conflict Course", "Test Prof", 
                                          "MW", "17:00", "19:00", 50);
        assertFalse(student.addCourse(conflictCourse));
    }

    @Test
    public void testAddCourse_FullCourse() {
        Course fullCourse = new Course("CIT999", "Full Course", "Test Prof", 
                                      "MW", "10:00", "11:00", 1);
        fullCourse.addStudent("002");
        assertFalse(student.addCourse(fullCourse));
    }

    @Test
    public void testDropCourse() {
        student.addCourse(course1);
        assertTrue(student.dropCourse(course1));
        assertFalse(student.isEnrolledIn(course1));
        assertFalse(course1.isStudentEnrolled("001"));
    }

    @Test
    public void testDropCourse_NotEnrolled() {
        assertFalse(student.dropCourse(course1));
    }

    @Test
    public void testDropCourse_Null() {
        assertFalse(student.dropCourse(null));
    }

    @Test
    public void testIsEnrolledIn() {
        assertFalse(student.isEnrolledIn(course1));
        student.addCourse(course1);
        assertTrue(student.isEnrolledIn(course1));
    }

    @Test
    public void testHasTimeConflict() {
        student.addCourse(course1);
        Course conflictCourse = new Course("CIT593", "Conflict Course", "Test Prof", 
                                          "MW", "17:00", "19:00", 50);
        assertTrue(student.hasTimeConflict(conflictCourse));
    }

    @Test
    public void testHasTimeConflict_NoConflict() {
        student.addCourse(course1);
        assertFalse(student.hasTimeConflict(course3));
    }

    @Test
    public void testGetGrade() {
        student.addCourse(course1);
        student.setGrade(course1, "A");
        assertEquals("A", student.getGrade(course1));
    }

    @Test
    public void testGetGrade_NoGrade() {
        student.addCourse(course1);
        assertNull(student.getGrade(course1));
    }

    @Test
    public void testSetGrade() {
        student.addCourse(course1);
        student.setGrade(course1, "A");
        assertEquals("A", student.getGrade(course1));
    }

    @Test
    public void testGetSchedule() {
        String schedule = student.getSchedule();
        assertTrue(schedule.contains("No courses enrolled"));
        
        student.addCourse(course1);
        schedule = student.getSchedule();
        assertTrue(schedule.contains("Test Student"));
        assertTrue(schedule.contains("CIT590"));
    }
}

