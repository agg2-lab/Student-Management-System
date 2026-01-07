package users;

import courses.Course;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a student in the student management system.
 * Extends User and provides functionality for managing courses and grades.
 * 
 * @author Adam Haney
 */
public class Student extends User {
    /** List of courses the student is enrolled in */
    private List<Course> courses;
    
    /** Map of courses to grades */
    private Map<Course, String> grades;

    /**
     * Constructor to initialize a Student object.
     * 
     * @param id the unique student identifier
     * @param name the student's full name
     * @param username the student's username
     * @param password the student's password
     * @param courses the list of courses the student is enrolled in
     * @param grades the map of courses to grades
     */
    public Student(String id, String name, String username, String password, 
                   List<Course> courses, Map<Course, String> grades) {
        super(id, name, username, password);
        this.courses = courses != null ? new ArrayList<>(courses) : new ArrayList<>();
        this.grades = grades != null ? new HashMap<>(grades) : new HashMap<>();
    }

    /**
     * Gets the list of courses the student is enrolled in.
     * 
     * @return a copy of the list of courses
     */
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Gets the map of courses to grades.
     * 
     * @return a copy of the grades map
     */
    public Map<Course, String> getGrades() {
        return new HashMap<>(grades);
    }

    /**
     * Adds a course to the student's schedule.
     * Checks for time conflicts and duplicate enrollment.
     * 
     * @param course the course to add
     * @return true if the course was added successfully, false otherwise
     */
    public boolean addCourse(Course course) {
        if (course == null) {
            return false;
        }
        
        // Check if already enrolled
        if (courses.contains(course)) {
            return false;
        }
        
        // Check for time conflicts
        for (Course enrolledCourse : courses) {
            if (course.hasTimeConflict(enrolledCourse)) {
                return false;
            }
        }
        
        // Check if course is full
        if (course.isFull()) {
            return false;
        }
        
        courses.add(course);
        course.addStudent(this.getId());
        return true;
    }

    /**
     * Drops a course from the student's schedule.
     * 
     * @param course the course to drop
     * @return true if the course was dropped successfully, false otherwise
     */
    public boolean dropCourse(Course course) {
        if (course == null) {
            return false;
        }
        
        if (courses.remove(course)) {
            course.removeStudent(this.getId());
            return true;
        }
        return false;
    }

    /**
     * Checks if the student is enrolled in a specific course.
     * 
     * @param course the course to check
     * @return true if enrolled, false otherwise
     */
    public boolean isEnrolledIn(Course course) {
        return courses.contains(course);
    }

    /**
     * Checks if the student has a time conflict with a course.
     * 
     * @param course the course to check for conflicts
     * @return true if there is a time conflict, false otherwise
     */
    public boolean hasTimeConflict(Course course) {
        for (Course enrolledCourse : courses) {
            if (course.hasTimeConflict(enrolledCourse)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the grade for a specific course.
     * 
     * @param course the course to get the grade for
     * @return the grade, or null if not found
     */
    public String getGrade(Course course) {
        return grades.get(course);
    }

    /**
     * Sets the grade for a specific course.
     * 
     * @param course the course
     * @param grade the grade to set
     */
    public void setGrade(Course course, String grade) {
        grades.put(course, grade);
    }

    /**
     * Gets the student's schedule as a formatted string.
     * 
     * @return a formatted string representing the schedule
     */
    public String getSchedule() {
        if (courses.isEmpty()) {
            return "No courses enrolled.";
        }
        
        StringBuilder schedule = new StringBuilder();
        schedule.append("Schedule for ").append(getName()).append(":\n");
        for (Course course : courses) {
            schedule.append(String.format("%s - %s (%s %s-%s)\n", 
                course.getCourseId(), 
                course.getCourseName(),
                course.getDays(),
                course.getStartTime(),
                course.getEndTime()));
        }
        return schedule.toString();
    }
}

