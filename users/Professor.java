package users;

import courses.Course;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a professor in the student management system.
 * Extends User and provides functionality for viewing courses and students.
 * 
 * @author Adam Haney
 */
public class Professor extends User {
    /** List of courses taught by this professor */
    private List<Course> courses;

    /**
     * Constructor to initialize a Professor object.
     * 
     * @param id the unique professor identifier
     * @param name the professor's full name
     * @param username the professor's username
     * @param password the professor's password
     */
    public Professor(String id, String name, String username, String password) {
        super(id, name, username, password);
        this.courses = new ArrayList<>();
    }

    /**
     * Gets the list of courses taught by this professor.
     * 
     * @return a copy of the list of courses
     */
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Adds a course to the professor's list of courses.
     * 
     * @param course the course to add
     */
    public void addCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
        }
    }

    /**
     * Removes a course from the professor's list of courses.
     * 
     * @param course the course to remove
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Checks if the professor teaches a specific course.
     * 
     * @param course the course to check
     * @return true if the professor teaches the course, false otherwise
     */
    public boolean teachesCourse(Course course) {
        return courses.contains(course);
    }

    /**
     * Gets all student IDs enrolled in courses taught by this professor.
     * 
     * @return a list of student IDs
     */
    public List<String> getAllStudentIds() {
        List<String> studentIds = new ArrayList<>();
        for (Course course : courses) {
            studentIds.addAll(course.getEnrolledStudentIds());
        }
        return studentIds;
    }

    /**
     * Gets student IDs enrolled in a specific course.
     * 
     * @param course the course to get students for
     * @return a list of student IDs enrolled in the course
     */
    public List<String> getStudentIdsForCourse(Course course) {
        if (courses.contains(course)) {
            return course.getEnrolledStudentIds();
        }
        return new ArrayList<>();
    }
}

