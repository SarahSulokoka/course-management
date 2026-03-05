import java.util.*;

public class Student {

    private String name;
    private String id;

    private List<Course> enrolledCourses;
    private Map<Course, Double> grades;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        enrolledCourses = new ArrayList<>();
        grades = new HashMap<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public Map<Course, Double> getGrades() {
        return grades;
    }

    // Enroll student in course
    public void enrollCourse(Course course) {

        if (course.addStudent()) {
            enrolledCourses.add(course);
            System.out.println("Student enrolled in course: " + course.getCourseName());
        } else {
            System.out.println("Course capacity reached!");
        }
    }

    // Assign grade
    public void assignGrade(Course course, double grade) {

        if (enrolledCourses.contains(course)) {
            grades.put(course, grade);
        } else {
            System.out.println("Student is not enrolled in this course.");
        }
    }
}