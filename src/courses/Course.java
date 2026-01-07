package courses;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a course in the student management system.
 * Contains course information and manages enrolled students.
 * 
 * @author Adam Haney
 */
public class Course {
    /** The unique course identifier */
    private String courseId;
    
    /** The name of the course */
    private String courseName;
    
    /** The name of the professor teaching the course */
    private String professor;
    
    /** The days the course meets (e.g., "MW", "TR", "MWF") */
    private String days;
    
    /** The start time of the course (format: "HH:mm") */
    private String startTime;
    
    /** The end time of the course (format: "HH:mm") */
    private String endTime;
    
    /** The maximum capacity of the course */
    private int capacity;
    
    /** List of student IDs enrolled in this course */
    private List<String> enrolledStudentIds;

    /**
     * Constructor to initialize a Course object.
     * 
     * @param courseId the unique course identifier
     * @param courseName the name of the course
     * @param professor the name of the professor teaching the course
     * @param days the days the course meets
     * @param startTime the start time of the course
     * @param endTime the end time of the course
     * @param capacity the maximum capacity of the course
     */
    public Course(String courseId, String courseName, String professor, String days, 
                  String startTime, String endTime, int capacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.professor = professor;
        this.days = days;
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;
        this.enrolledStudentIds = new ArrayList<>();
    }

    /**
     * Gets the course ID.
     * 
     * @return the course ID
     */
    public String getCourseId() {
        return courseId;
    }

    /**
     * Gets the course name.
     * 
     * @return the course name
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Gets the professor's name.
     * 
     * @return the professor's name
     */
    public String getProfessor() {
        return professor;
    }

    /**
     * Gets the days the course meets.
     * 
     * @return the days the course meets
     */
    public String getDays() {
        return days;
    }

    /**
     * Gets the start time.
     * 
     * @return the start time
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * Gets the end time.
     * 
     * @return the end time
     */
    public String getEndTime() {
        return endTime;
    }

    /**
     * Gets the capacity.
     * 
     * @return the capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Gets the list of enrolled student IDs.
     * 
     * @return the list of enrolled student IDs
     */
    public List<String> getEnrolledStudentIds() {
        return new ArrayList<>(enrolledStudentIds);
    }

    /**
     * Checks if the course has a time conflict with another course.
     * Two courses conflict if they share at least one day and their time ranges overlap.
     * 
     * @param other the other course to check for conflicts
     * @return true if there is a time conflict, false otherwise
     */
    public boolean hasTimeConflict(Course other) {
        if (other == null) {
            return false;
        }
        
        // Check if days overlap
        boolean daysOverlap = false;
        for (char day : this.days.toCharArray()) {
            if (other.days.indexOf(day) != -1) {
                daysOverlap = true;
                break;
            }
        }
        
        if (!daysOverlap) {
            return false;
        }
        
        // Check if time ranges overlap
        return timeRangesOverlap(this.startTime, this.endTime, other.startTime, other.endTime);
    }

    /**
     * Checks if two time ranges overlap.
     * 
     * @param start1 the start time of the first range
     * @param end1 the end time of the first range
     * @param start2 the start time of the second range
     * @param end2 the end time of the second range
     * @return true if the time ranges overlap, false otherwise
     */
    private boolean timeRangesOverlap(String start1, String end1, String start2, String end2) {
        int start1Minutes = timeToMinutes(start1);
        int end1Minutes = timeToMinutes(end1);
        int start2Minutes = timeToMinutes(start2);
        int end2Minutes = timeToMinutes(end2);
        
        // Check if ranges overlap: start1 < end2 && start2 < end1
        return start1Minutes < end2Minutes && start2Minutes < end1Minutes;
    }

    /**
     * Converts a time string (HH:mm) to minutes since midnight.
     * 
     * @param time the time string in HH:mm format
     * @return the number of minutes since midnight
     */
    private int timeToMinutes(String time) {
        String[] parts = time.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }

    /**
     * Adds a student to the course.
     * 
     * @param studentId the ID of the student to add
     * @return true if the student was added successfully, false if already enrolled or at capacity
     */
    public boolean addStudent(String studentId) {
        if (enrolledStudentIds.contains(studentId)) {
            return false;
        }
        if (enrolledStudentIds.size() >= capacity) {
            return false;
        }
        enrolledStudentIds.add(studentId);
        return true;
    }

    /**
     * Removes a student from the course.
     * 
     * @param studentId the ID of the student to remove
     * @return true if the student was removed successfully, false if not enrolled
     */
    public boolean removeStudent(String studentId) {
        return enrolledStudentIds.remove(studentId);
    }

    /**
     * Checks if a student is enrolled in this course.
     * 
     * @param studentId the ID of the student to check
     * @return true if the student is enrolled, false otherwise
     */
    public boolean isStudentEnrolled(String studentId) {
        return enrolledStudentIds.contains(studentId);
    }

    /**
     * Gets the number of currently enrolled students.
     * 
     * @return the number of enrolled students
     */
    public int getEnrollmentCount() {
        return enrolledStudentIds.size();
    }

    /**
     * Checks if the course is full.
     * 
     * @return true if the course is at capacity, false otherwise
     */
    public boolean isFull() {
        return enrolledStudentIds.size() >= capacity;
    }

    /**
     * Sets the capacity of the course.
     * 
     * @param capacity the new capacity
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Sets the professor teaching the course.
     * 
     * @param professor the name of the professor
     */
    public void setProfessor(String professor) {
        this.professor = professor;
    }
}
