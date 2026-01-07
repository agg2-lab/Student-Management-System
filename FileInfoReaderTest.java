import files.FileInfoReader;
import courses.Course;
import users.Student;
import users.Professor;
import users.Admin;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

/**
 * Unit tests for the FileInfoReader class.
 * 
 * @author Adam Haney
 */
public class FileInfoReaderTest {

    @Test
    public void testLoadCourses() {
        List<Course> courses = FileInfoReader.loadCourses("courseInfo.txt");
        assertNotNull(courses);
        assertTrue(courses.size() > 0);
        
        // Check first course
        Course firstCourse = courses.get(0);
        assertEquals("CIT590", firstCourse.getCourseId());
        assertEquals("Programming Languages and Techniques", firstCourse.getCourseName());
    }

    @Test
    public void testLoadCourses_InvalidFile() {
        List<Course> courses = FileInfoReader.loadCourses("nonexistent.txt");
        assertNotNull(courses);
        assertEquals(0, courses.size());
    }

    @Test
    public void testLoadProfessors() {
        List<Professor> professors = FileInfoReader.loadProfessors("profInfo.txt");
        assertNotNull(professors);
        assertTrue(professors.size() > 0);
        
        // Check first professor
        Professor firstProf = professors.get(0);
        assertEquals("001", firstProf.getId());
        assertEquals("Clayton Greenberg", firstProf.getName());
    }

    @Test
    public void testLoadProfessors_InvalidFile() {
        List<Professor> professors = FileInfoReader.loadProfessors("nonexistent.txt");
        assertNotNull(professors);
        assertEquals(0, professors.size());
    }

    @Test
    public void testLoadAdmins() {
        List<Admin> admins = FileInfoReader.loadAdmins("adminInfo.txt");
        assertNotNull(admins);
        assertTrue(admins.size() > 0);
        
        // Check first admin
        Admin firstAdmin = admins.get(0);
        assertEquals("001", firstAdmin.getId());
        assertEquals("admin", firstAdmin.getName());
    }

    @Test
    public void testLoadAdmins_InvalidFile() {
        List<Admin> admins = FileInfoReader.loadAdmins("nonexistent.txt");
        assertNotNull(admins);
        assertEquals(0, admins.size());
    }

    @Test
    public void testLoadStudents() {
        // First load courses
        List<Course> courses = FileInfoReader.loadCourses("courseInfo.txt");
        assertNotNull(courses);
        
        // Then load students
        List<Student> students = FileInfoReader.loadStudents("studentInfo.txt", courses);
        assertNotNull(students);
        assertTrue(students.size() > 0);
        
        // Check first student
        Student firstStudent = students.get(0);
        assertEquals("001", firstStudent.getId());
        assertEquals("StudentName1", firstStudent.getName());
    }

    @Test
    public void testLoadStudents_InvalidFile() {
        List<Course> courses = FileInfoReader.loadCourses("courseInfo.txt");
        List<Student> students = FileInfoReader.loadStudents("nonexistent.txt", courses);
        assertNotNull(students);
        assertEquals(0, students.size());
    }

    @Test
    public void testLoadStudents_WithCourses() {
        List<Course> courses = FileInfoReader.loadCourses("courseInfo.txt");
        List<Student> students = FileInfoReader.loadStudents("studentInfo.txt", courses);
        
        // Check that students have courses loaded
        if (!students.isEmpty()) {
            Student student = students.get(0);
            assertNotNull(student.getCourses());
        }
    }
}

