import courses.Course;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 * Unit tests for the Course class.
 * 
 * @author Adam Haney
 */
public class CourseTest {
    private Course course1;
    private Course course2;
    private Course course3;

    @Before
    public void setUp() {
        course1 = new Course("CIT590", "Programming Languages", "Brandon L Krakowsky", 
                            "MW", "16:30", "18:00", 110);
        course2 = new Course("CIT591", "Software Development", "Arvind Bhusnurmath", 
                            "MW", "12:00", "13:30", 120);
        course3 = new Course("CIT592", "Math Foundations", "Clayton Greenberg", 
                            "TR", "10:00", "11:00", 72);
    }

    @Test
    public void testGetCourseId() {
        assertEquals("CIT590", course1.getCourseId());
    }

    @Test
    public void testGetCourseName() {
        assertEquals("Programming Languages", course1.getCourseName());
    }

    @Test
    public void testGetProfessor() {
        assertEquals("Brandon L Krakowsky", course1.getProfessor());
    }

    @Test
    public void testGetDays() {
        assertEquals("MW", course1.getDays());
    }

    @Test
    public void testGetStartTime() {
        assertEquals("16:30", course1.getStartTime());
    }

    @Test
    public void testGetEndTime() {
        assertEquals("18:00", course1.getEndTime());
    }

    @Test
    public void testGetCapacity() {
        assertEquals(110, course1.getCapacity());
    }

    @Test
    public void testHasTimeConflict_SameDayOverlapping() {
        Course conflictCourse = new Course("CIT593", "Test Course", "Test Prof", 
                                          "MW", "17:00", "19:00", 50);
        assertTrue(course1.hasTimeConflict(conflictCourse));
    }

    @Test
    public void testHasTimeConflict_SameDayNonOverlapping() {
        Course noConflictCourse = new Course("CIT593", "Test Course", "Test Prof", 
                                            "MW", "14:00", "15:00", 50);
        assertFalse(course1.hasTimeConflict(noConflictCourse));
    }

    @Test
    public void testHasTimeConflict_DifferentDays() {
        assertFalse(course1.hasTimeConflict(course3));
    }

    @Test
    public void testHasTimeConflict_AdjacentTimes() {
        Course adjacentCourse = new Course("CIT593", "Test Course", "Test Prof", 
                                          "MW", "18:00", "19:00", 50);
        assertFalse(course1.hasTimeConflict(adjacentCourse));
    }

    @Test
    public void testHasTimeConflict_Null() {
        assertFalse(course1.hasTimeConflict(null));
    }

    @Test
    public void testAddStudent() {
        assertTrue(course1.addStudent("001"));
        assertTrue(course1.isStudentEnrolled("001"));
    }

    @Test
    public void testAddStudent_Duplicate() {
        course1.addStudent("001");
        assertFalse(course1.addStudent("001"));
    }

    @Test
    public void testAddStudent_AtCapacity() {
        Course smallCourse = new Course("CIT999", "Small Course", "Test Prof", 
                                       "MW", "10:00", "11:00", 1);
        smallCourse.addStudent("001");
        assertFalse(smallCourse.addStudent("002"));
    }

    @Test
    public void testRemoveStudent() {
        course1.addStudent("001");
        assertTrue(course1.removeStudent("001"));
        assertFalse(course1.isStudentEnrolled("001"));
    }

    @Test
    public void testRemoveStudent_NotEnrolled() {
        assertFalse(course1.removeStudent("999"));
    }

    @Test
    public void testIsStudentEnrolled() {
        course1.addStudent("001");
        assertTrue(course1.isStudentEnrolled("001"));
        assertFalse(course1.isStudentEnrolled("002"));
    }

    @Test
    public void testGetEnrollmentCount() {
        assertEquals(0, course1.getEnrollmentCount());
        course1.addStudent("001");
        assertEquals(1, course1.getEnrollmentCount());
        course1.addStudent("002");
        assertEquals(2, course1.getEnrollmentCount());
    }

    @Test
    public void testIsFull() {
        Course smallCourse = new Course("CIT999", "Small Course", "Test Prof", 
                                       "MW", "10:00", "11:00", 1);
        assertFalse(smallCourse.isFull());
        smallCourse.addStudent("001");
        assertTrue(smallCourse.isFull());
    }

    @Test
    public void testSetCapacity() {
        course1.setCapacity(200);
        assertEquals(200, course1.getCapacity());
    }

    @Test
    public void testSetProfessor() {
        course1.setProfessor("New Professor");
        assertEquals("New Professor", course1.getProfessor());
    }

    @Test
    public void testGetEnrolledStudentIds() {
        course1.addStudent("001");
        course1.addStudent("002");
        var studentIds = course1.getEnrolledStudentIds();
        assertEquals(2, studentIds.size());
        assertTrue(studentIds.contains("001"));
        assertTrue(studentIds.contains("002"));
    }
}

