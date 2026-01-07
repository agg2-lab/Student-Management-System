import courses.Course;
import files.FileInfoReader;
import users.Student;
import users.Professor;
import users.Admin;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main controller class for the student management system.
 * Handles user interactions, menu navigation, and system operations.
 * 
 * @author Adam Haney
 */
public class Controller {
    /** List of all courses in the system */
    private List<Course> courses;
    
    /** List of all students in the system */
    private List<Student> students;
    
    /** List of all professors in the system */
    private List<Professor> professors;
    
    /** List of all administrators in the system */
    private List<Admin> admins;
    
    /** Scanner for user input */
    private Scanner scanner;

    /**
     * Constructor to initialize the Controller with data from files.
     * 
     * @param courseFilePath path to the course information file
     * @param studentFilePath path to the student information file
     * @param professorFilePath path to the professor information file
     * @param adminFilePath path to the admin information file
     */
    public Controller(String courseFilePath, String studentFilePath, 
                     String professorFilePath, String adminFilePath) {
        this.scanner = new Scanner(System.in);
        
        // Load professors first (needed for course validation)
        this.professors = FileInfoReader.loadProfessors(professorFilePath);
        
        // Load courses
        this.courses = FileInfoReader.loadCourses(courseFilePath);
        
        // Link courses to professors
        linkCoursesToProfessors();
        
        // Load students (needs courses)
        this.students = FileInfoReader.loadStudents(studentFilePath, courses);
        
        // Load admins
        this.admins = FileInfoReader.loadAdmins(adminFilePath);
    }

    /**
     * Links courses to their respective professors.
     */
    private void linkCoursesToProfessors() {
        for (Course course : courses) {
            Professor prof = findProfessorByName(course.getProfessor());
            if (prof != null) {
                prof.addCourse(course);
            }
        }
    }

    /**
     * Finds a professor by name.
     * 
     * @param name the professor's name
     * @return the Professor object, or null if not found
     */
    private Professor findProfessorByName(String name) {
        for (Professor prof : professors) {
            if (prof.getName().equals(name)) {
                return prof;
            }
        }
        return null;
    }

    /**
     * Starts the main system loop.
     */
    public void start() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Student Login");
            System.out.println("2. Professor Login");
            System.out.println("3. Administrator Login");
            System.out.println("4. Quit");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    studentLogin();
                    break;
                case 2:
                    professorLogin();
                    break;
                case 3:
                    adminLogin();
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Handles student login and menu.
     */
    private void studentLogin() {
        System.out.print("\nEnter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        Student student = findStudentByCredentials(username, password);
        
        if (student != null) {
            System.out.println("\nWelcome, " + student.getName() + "!");
            studentMenu(student);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    /**
     * Displays and handles the student menu.
     * 
     * @param student the logged-in student
     */
    private void studentMenu(Student student) {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n=== Student Menu ===");
            System.out.println("1. View all courses");
            System.out.println("2. Add a course");
            System.out.println("3. Drop a course");
            System.out.println("4. View my schedule");
            System.out.println("5. View my grades");
            System.out.println("6. Return to main menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewAllCourses();
                    break;
                case 2:
                    addCourseForStudent(student);
                    break;
                case 3:
                    dropCourseForStudent(student);
                    break;
                case 4:
                    viewStudentSchedule(student);
                    break;
                case 5:
                    viewStudentGrades(student);
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Displays all available courses.
     */
    private void viewAllCourses() {
        System.out.println("\n=== All Courses ===");
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        
        for (Course course : courses) {
            System.out.println(String.format("%s - %s | Professor: %s | %s %s-%s | Capacity: %d/%d",
                course.getCourseId(),
                course.getCourseName(),
                course.getProfessor(),
                course.getDays(),
                course.getStartTime(),
                course.getEndTime(),
                course.getEnrollmentCount(),
                course.getCapacity()));
        }
    }

    /**
     * Handles adding a course for a student.
     * 
     * @param student the student adding the course
     */
    private void addCourseForStudent(Student student) {
        System.out.print("\nEnter course ID to add: ");
        String courseId = scanner.nextLine().trim();
        
        Course course = findCourseById(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        
        if (student.isEnrolledIn(course)) {
            System.out.println("You are already enrolled in this course.");
            return;
        }
        
        if (student.hasTimeConflict(course)) {
            System.out.println("This course has a time conflict with one of your enrolled courses.");
            return;
        }
        
        if (course.isFull()) {
            System.out.println("This course is full.");
            return;
        }
        
        if (student.addCourse(course)) {
            System.out.println("Successfully added " + course.getCourseId() + " - " + course.getCourseName());
        } else {
            System.out.println("Failed to add course.");
        }
    }

    /**
     * Handles dropping a course for a student.
     * 
     * @param student the student dropping the course
     */
    private void dropCourseForStudent(Student student) {
        System.out.print("\nEnter course ID to drop: ");
        String courseId = scanner.nextLine().trim();
        
        Course course = findCourseById(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        
        if (!student.isEnrolledIn(course)) {
            System.out.println("You are not enrolled in this course.");
            return;
        }
        
        if (student.dropCourse(course)) {
            System.out.println("Successfully dropped " + course.getCourseId() + " - " + course.getCourseName());
        } else {
            System.out.println("Failed to drop course.");
        }
    }

    /**
     * Displays a student's schedule.
     * 
     * @param student the student
     */
    private void viewStudentSchedule(Student student) {
        System.out.println("\n" + student.getSchedule());
    }

    /**
     * Displays a student's grades.
     * 
     * @param student the student
     */
    private void viewStudentGrades(Student student) {
        System.out.println("\n=== Grades for " + student.getName() + " ===");
        var grades = student.getGrades();
        
        if (grades.isEmpty()) {
            System.out.println("No grades available.");
            return;
        }
        
        for (Course course : student.getCourses()) {
            String grade = grades.get(course);
            if (grade != null) {
                System.out.println(course.getCourseId() + " - " + course.getCourseName() + ": " + grade);
            }
        }
    }

    /**
     * Handles professor login and menu.
     */
    private void professorLogin() {
        System.out.print("\nEnter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        Professor professor = findProfessorByCredentials(username, password);
        
        if (professor != null) {
            System.out.println("\nWelcome, Professor " + professor.getName() + "!");
            professorMenu(professor);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    /**
     * Displays and handles the professor menu.
     * 
     * @param professor the logged-in professor
     */
    private void professorMenu(Professor professor) {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n=== Professor Menu ===");
            System.out.println("1. View my courses");
            System.out.println("2. View students in my courses");
            System.out.println("3. Return to main menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewProfessorCourses(professor);
                    break;
                case 2:
                    viewStudentsInProfessorCourses(professor);
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Displays courses taught by a professor.
     * 
     * @param professor the professor
     */
    private void viewProfessorCourses(Professor professor) {
        System.out.println("\n=== Courses Taught by " + professor.getName() + " ===");
        List<Course> profCourses = professor.getCourses();
        
        if (profCourses.isEmpty()) {
            System.out.println("No courses assigned.");
            return;
        }
        
        for (Course course : profCourses) {
            System.out.println(String.format("%s - %s | %s %s-%s | Capacity: %d/%d",
                course.getCourseId(),
                course.getCourseName(),
                course.getDays(),
                course.getStartTime(),
                course.getEndTime(),
                course.getEnrollmentCount(),
                course.getCapacity()));
        }
    }

    /**
     * Displays students enrolled in a professor's courses.
     * 
     * @param professor the professor
     */
    private void viewStudentsInProfessorCourses(Professor professor) {
        System.out.println("\n=== Students in Your Courses ===");
        List<Course> profCourses = professor.getCourses();
        
        if (profCourses.isEmpty()) {
            System.out.println("No courses assigned.");
            return;
        }
        
        for (Course course : profCourses) {
            System.out.println("\n" + course.getCourseId() + " - " + course.getCourseName() + ":");
            List<String> studentIds = course.getEnrolledStudentIds();
            
            if (studentIds.isEmpty()) {
                System.out.println("  No students enrolled.");
            } else {
                for (String studentId : studentIds) {
                    Student student = findStudentById(studentId);
                    if (student != null) {
                        System.out.println("  " + studentId + " - " + student.getName());
                    }
                }
            }
        }
    }

    /**
     * Handles admin login and menu.
     */
    private void adminLogin() {
        System.out.print("\nEnter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        Admin admin = findAdminByCredentials(username, password);
        
        if (admin != null) {
            System.out.println("\nWelcome, Admin " + admin.getName() + "!");
            adminMenu(admin);
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    /**
     * Displays and handles the admin menu.
     * 
     * @param admin the logged-in admin
     */
    private void adminMenu(Admin admin) {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n=== Administrator Menu ===");
            System.out.println("1. View all courses");
            System.out.println("2. Add a course");
            System.out.println("3. Delete a course");
            System.out.println("4. View all students");
            System.out.println("5. Add a student");
            System.out.println("6. Delete a student");
            System.out.println("7. View all professors");
            System.out.println("8. Add a professor");
            System.out.println("9. Delete a professor");
            System.out.println("10. Return to main menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    viewAllCourses();
                    break;
                case 2:
                    addCourse();
                    break;
                case 3:
                    deleteCourse();
                    break;
                case 4:
                    viewAllStudents();
                    break;
                case 5:
                    addStudent();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    viewAllProfessors();
                    break;
                case 8:
                    addProfessor();
                    break;
                case 9:
                    deleteProfessor();
                    break;
                case 10:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Handles adding a new course by admin.
     */
    private void addCourse() {
        System.out.print("\nEnter course ID: ");
        String courseId = scanner.nextLine().trim();
        
        if (findCourseById(courseId) != null) {
            System.out.println("Course with this ID already exists.");
            return;
        }
        
        System.out.print("Enter course name: ");
        String courseName = scanner.nextLine().trim();
        
        System.out.print("Enter professor name: ");
        String professorName = scanner.nextLine().trim();
        
        Professor professor = findProfessorByName(professorName);
        if (professor == null) {
            System.out.println("Professor not found. Please add the professor first.");
            return;
        }
        
        System.out.print("Enter days (e.g., MW, TR, MWF): ");
        String days = scanner.nextLine().trim();
        
        System.out.print("Enter start time (HH:mm): ");
        String startTime = scanner.nextLine().trim();
        
        System.out.print("Enter end time (HH:mm): ");
        String endTime = scanner.nextLine().trim();
        
        System.out.print("Enter capacity: ");
        int capacity = getIntInput();
        
        Course newCourse = new Course(courseId, courseName, professorName, days, startTime, endTime, capacity);
        
        // Check for time conflicts with professor's other courses
        for (Course existingCourse : professor.getCourses()) {
            if (newCourse.hasTimeConflict(existingCourse)) {
                System.out.println("This course has a time conflict with another course taught by this professor.");
                return;
            }
        }
        
        courses.add(newCourse);
        professor.addCourse(newCourse);
        System.out.println("Successfully added course: " + courseId + " - " + courseName);
    }

    /**
     * Handles deleting a course by admin.
     */
    private void deleteCourse() {
        System.out.print("\nEnter course ID to delete: ");
        String courseId = scanner.nextLine().trim();
        
        Course course = findCourseById(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        
        // Remove course from all students
        for (Student student : students) {
            student.dropCourse(course);
        }
        
        // Remove course from professor
        Professor prof = findProfessorByName(course.getProfessor());
        if (prof != null) {
            prof.removeCourse(course);
        }
        
        courses.remove(course);
        System.out.println("Successfully deleted course: " + courseId);
    }

    /**
     * Displays all students.
     */
    private void viewAllStudents() {
        System.out.println("\n=== All Students ===");
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        
        for (Student student : students) {
            System.out.println(String.format("%s - %s (Username: %s)",
                student.getId(),
                student.getName(),
                student.getUsername()));
        }
    }

    /**
     * Handles adding a new student by admin.
     */
    private void addStudent() {
        System.out.print("\nEnter student ID: ");
        String studentId = scanner.nextLine().trim();
        
        if (findStudentById(studentId) != null) {
            System.out.println("Student with this ID already exists.");
            return;
        }
        
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine().trim();
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        if (findStudentByUsername(username) != null) {
            System.out.println("Username already exists.");
            return;
        }
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        Student newStudent = new Student(studentId, studentName, username, password, 
                                        new ArrayList<>(), new java.util.HashMap<>());
        students.add(newStudent);
        System.out.println("Successfully added student: " + studentId + " - " + studentName);
    }

    /**
     * Handles deleting a student by admin.
     */
    private void deleteStudent() {
        System.out.print("\nEnter student ID to delete: ");
        String studentId = scanner.nextLine().trim();
        
        Student student = findStudentById(studentId);
        
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        // Drop student from all courses
        for (Course course : student.getCourses()) {
            course.removeStudent(studentId);
        }
        
        students.remove(student);
        System.out.println("Successfully deleted student: " + studentId);
    }

    /**
     * Displays all professors.
     */
    private void viewAllProfessors() {
        System.out.println("\n=== All Professors ===");
        if (professors.isEmpty()) {
            System.out.println("No professors in the system.");
            return;
        }
        
        for (Professor professor : professors) {
            System.out.println(String.format("%s - %s (Username: %s)",
                professor.getId(),
                professor.getName(),
                professor.getUsername()));
        }
    }

    /**
     * Handles adding a new professor by admin.
     */
    private void addProfessor() {
        System.out.print("\nEnter professor name: ");
        String professorName = scanner.nextLine().trim();
        
        System.out.print("Enter professor ID: ");
        String professorId = scanner.nextLine().trim();
        
        if (findProfessorById(professorId) != null) {
            System.out.println("Professor with this ID already exists.");
            return;
        }
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        if (findProfessorByUsername(username) != null) {
            System.out.println("Username already exists.");
            return;
        }
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        Professor newProfessor = new Professor(professorId, professorName, username, password);
        professors.add(newProfessor);
        System.out.println("Successfully added professor: " + professorId + " - " + professorName);
    }

    /**
     * Handles deleting a professor by admin.
     */
    private void deleteProfessor() {
        System.out.print("\nEnter professor ID to delete: ");
        String professorId = scanner.nextLine().trim();
        
        Professor professor = findProfessorById(professorId);
        
        if (professor == null) {
            System.out.println("Professor not found.");
            return;
        }
        
        // Check if professor teaches any courses
        if (!professor.getCourses().isEmpty()) {
            System.out.println("Cannot delete professor. They are assigned to courses. Please reassign courses first.");
            return;
        }
        
        professors.remove(professor);
        System.out.println("Successfully deleted professor: " + professorId);
    }

    /**
     * Helper method to get integer input from user.
     * 
     * @return the integer input
     */
    private int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    /**
     * Finds a course by its ID.
     * 
     * @param courseId the course ID
     * @return the Course object, or null if not found
     */
    private Course findCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getCourseId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    /**
     * Finds a student by credentials.
     * 
     * @param username the username
     * @param password the password
     * @return the Student object, or null if not found
     */
    private Student findStudentByCredentials(String username, String password) {
        for (Student student : students) {
            if (student.login(username, password)) {
                return student;
            }
        }
        return null;
    }

    /**
     * Finds a student by ID.
     * 
     * @param studentId the student ID
     * @return the Student object, or null if not found
     */
    private Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    /**
     * Finds a student by username.
     * 
     * @param username the username
     * @return the Student object, or null if not found
     */
    private Student findStudentByUsername(String username) {
        for (Student student : students) {
            if (student.getUsername().equals(username)) {
                return student;
            }
        }
        return null;
    }

    /**
     * Finds a professor by credentials.
     * 
     * @param username the username
     * @param password the password
     * @return the Professor object, or null if not found
     */
    private Professor findProfessorByCredentials(String username, String password) {
        for (Professor professor : professors) {
            if (professor.login(username, password)) {
                return professor;
            }
        }
        return null;
    }

    /**
     * Finds a professor by ID.
     * 
     * @param professorId the professor ID
     * @return the Professor object, or null if not found
     */
    private Professor findProfessorById(String professorId) {
        for (Professor professor : professors) {
            if (professor.getId().equals(professorId)) {
                return professor;
            }
        }
        return null;
    }

    /**
     * Finds a professor by username.
     * 
     * @param username the username
     * @return the Professor object, or null if not found
     */
    private Professor findProfessorByUsername(String username) {
        for (Professor professor : professors) {
            if (professor.getUsername().equals(username)) {
                return professor;
            }
        }
        return null;
    }

    /**
     * Finds an admin by credentials.
     * 
     * @param username the username
     * @param password the password
     * @return the Admin object, or null if not found
     */
    private Admin findAdminByCredentials(String username, String password) {
        for (Admin admin : admins) {
            if (admin.login(username, password)) {
                return admin;
            }
        }
        return null;
    }

    /**
     * Main method to start the application.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // File paths - adjust these if files are in a different location
        String courseFilePath = "courseInfo.txt";
        String studentFilePath = "studentInfo.txt";
        String professorFilePath = "profInfo.txt";
        String adminFilePath = "adminInfo.txt";
        
        Controller controller = new Controller(courseFilePath, studentFilePath, 
                                              professorFilePath, adminFilePath);
        controller.start();
    }
}

