import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Student student = new Student("John Doe", "S101");

        while (true) {

            System.out.println("\n===== Course Management System =====");
            System.out.println("1. Add Course");
            System.out.println("2. Enroll Student");
            System.out.println("3. Assign Grade");
            System.out.println("4. Calculate Overall Grade");
            System.out.println("5. Total Enrolled Students");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    scanner.nextLine();

                    System.out.print("Course Code: ");
                    String code = scanner.nextLine();

                    System.out.print("Course Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Capacity: ");
                    int cap = scanner.nextInt();

                    CourseManagement.addCourse(code, name, cap);

                    break;

                case 2:

                    List<Course> courses = CourseManagement.getCourses();

                    if (courses.isEmpty()) {
                        System.out.println("No courses available.");
                        break;
                    }

                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println(i + ": " + courses.get(i).getCourseName());
                    }

                    System.out.print("Select course index: ");
                    int index = scanner.nextInt();

                    CourseManagement.enrollStudent(student, courses.get(index));

                    break;

                case 3:

                    courses = CourseManagement.getCourses();

                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println(i + ": " + courses.get(i).getCourseName());
                    }

                    System.out.print("Select course: ");
                    index = scanner.nextInt();

                    System.out.print("Enter grade: ");
                    double grade = scanner.nextDouble();

                    CourseManagement.assignGrade(student, courses.get(index), grade);

                    break;

                case 4:

                    double avg = CourseManagement.calculateOverallGrade(student);

                    System.out.println("Overall Grade: " + avg);

                    break;

                case 5:

                    System.out.println("Total Enrolled Students: "
                            + Course.getTotalEnrolledStudents());

                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}