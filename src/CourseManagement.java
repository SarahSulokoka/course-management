import java.util.*;

public class CourseManagement {

    private static List<Course> courses = new ArrayList<>();

    public static void addCourse(String code, String name, int capacity) {

        Course course = new Course(code, name, capacity);
        courses.add(course);

        System.out.println("Course added successfully.");
    }

    public static List<Course> getCourses() {
        return courses;
    }

    public static void enrollStudent(Student student, Course course) {

        student.enrollCourse(course);
    }

    public static void assignGrade(Student student, Course course, double grade) {

        student.assignGrade(course, grade);
    }

    public static double calculateOverallGrade(Student student) {

        Map<Course, Double> grades = student.getGrades();

        double total = 0;

        for (double g : grades.values()) {
            total += g;
        }

        if (grades.size() == 0)
            return 0;

        return total / grades.size();
    }
}