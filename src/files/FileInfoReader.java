package files;

import courses.Course;
import users.Student;
import users.Professor;
import users.Admin;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for reading and parsing data files for the student management system.
 * Handles loading courses, students, professors, and administrators from text files.
 * 
 * @author Adam Haney
 */
public class FileInfoReader {
    
    /**
     * Loads courses from a file.
     * Expected format: courseId; courseName; professor; days; startTime; endTime; capacity
     * 
     * @param filePath the path to the course information file
     * @return a list of Course objects
     */
    public static List<Course> loadCourses(String filePath) {
        List<Course> courseList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                String[] courseData = line.split(";");
                if (courseData.length < 7) {
                    continue;
                }
                
                String courseId = courseData[0].trim();
                String courseName = courseData[1].trim();
                String professor = courseData[2].trim();
                String days = courseData[3].trim();
                String startTime = courseData[4].trim();
                String endTime = courseData[5].trim();
                int capacity = Integer.parseInt(courseData[6].trim());
                
                Course course = new Course(courseId, courseName, professor, days, startTime, endTime, capacity);
                courseList.add(course);
            }
        } catch (IOException e) {
            System.err.println("Error reading course file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing capacity: " + e.getMessage());
        }
        return courseList;
    }

    /**
     * Loads students from a file.
     * Expected format: studentId; studentName; username; password; courseId: grade, courseId: grade, ...
     * 
     * @param filePath the path to the student information file
     * @param allCourses the list of all available courses (needed to match course IDs)
     * @return a list of Student objects
     */
    public static List<Student> loadStudents(String filePath, List<Course> allCourses) {
        List<Student> studentList = new ArrayList<>();
        Map<String, Course> courseMap = createCourseMap(allCourses);
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                String[] studentData = line.split(";");
                if (studentData.length < 4) {
                    continue;
                }
                
                String studentId = studentData[0].trim();
                String studentName = studentData[1].trim();
                String username = studentData[2].trim();
                String password = studentData[3].trim();
                
                List<Course> courses = new ArrayList<>();
                Map<Course, String> grades = new HashMap<>();
                
                // Parse course:grade pairs (starting from index 4)
                if (studentData.length > 4) {
                    String courseGradeString = studentData[4].trim();
                    String[] courseGradePairs = courseGradeString.split(",");
                    
                    for (String pair : courseGradePairs) {
                        pair = pair.trim();
                        String[] parts = pair.split(":");
                        if (parts.length == 2) {
                            String courseId = parts[0].trim();
                            String grade = parts[1].trim();
                            
                            Course course = courseMap.get(courseId);
                            if (course != null) {
                                courses.add(course);
                                grades.put(course, grade);
                                course.addStudent(studentId);
                            }
                        }
                    }
                }
                
                Student student = new Student(studentId, studentName, username, password, courses, grades);
                studentList.add(student);
            }
        } catch (IOException e) {
            System.err.println("Error reading student file: " + e.getMessage());
        }
        return studentList;
    }

    /**
     * Loads professors from a file.
     * Expected format: professorName; professorId; username; password
     * 
     * @param filePath the path to the professor information file
     * @return a list of Professor objects
     */
    public static List<Professor> loadProfessors(String filePath) {
        List<Professor> professorList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                String[] professorData = line.split(";");
                if (professorData.length < 4) {
                    continue;
                }
                
                String professorName = professorData[0].trim();
                String professorId = professorData[1].trim();
                String username = professorData[2].trim();
                String password = professorData[3].trim();
                
                Professor professor = new Professor(professorId, professorName, username, password);
                professorList.add(professor);
            }
        } catch (IOException e) {
            System.err.println("Error reading professor file: " + e.getMessage());
        }
        return professorList;
    }

    /**
     * Loads administrators from a file.
     * Expected format: adminId; adminName; username; password
     * 
     * @param filePath the path to the admin information file
     * @return a list of Admin objects
     */
    public static List<Admin> loadAdmins(String filePath) {
        List<Admin> adminList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                String[] adminData = line.split(";");
                if (adminData.length < 4) {
                    continue;
                }
                
                String adminId = adminData[0].trim();
                String adminName = adminData[1].trim();
                String username = adminData[2].trim();
                String password = adminData[3].trim();
                
                Admin admin = new Admin(adminId, adminName, username, password);
                adminList.add(admin);
            }
        } catch (IOException e) {
            System.err.println("Error reading admin file: " + e.getMessage());
        }
        return adminList;
    }

    /**
     * Creates a map of course IDs to Course objects for quick lookup.
     * 
     * @param courses the list of courses
     * @return a map with course IDs as keys and Course objects as values
     */
    private static Map<String, Course> createCourseMap(List<Course> courses) {
        Map<String, Course> courseMap = new HashMap<>();
        for (Course course : courses) {
            courseMap.put(course.getCourseId(), course);
        }
        return courseMap;
    }
}
