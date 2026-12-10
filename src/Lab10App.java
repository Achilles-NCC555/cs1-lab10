import java.util.Scanner;

/**
 * Title: The Lab10App Class
 *
 * Description: Tests adding students at different positions in a course,
 * displaying student information, calculating exam averages, and finding
 * the student with the lowest score for each exam.
 *
 * @author Achilles Weinreb
 */
public class Lab10App
{
    public static void main(String[] args) {
        // Create an empty course and display the number of students.
        Course course = new Course();
        System.out.println("The number of students is: " + course.getNumStudents());

        // Add the first student at position 0.
        double[] grades = {78.0, 93.5, 91.0, 88.5};
        Student student1 = new Student("1234", "Donald", "Trump", grades);
        course.addStudentAtAnyPosition(student1, 0);

        // An invalid position places the second student at the end.
        Student student2 = new Student("2345", "Joe", "Biden",
                new double[] {82.0, 67.5, 90.0, 85.0});
        course.addStudentAtAnyPosition(student2, 5);
        System.out.println("The number of students is: " + course.getNumStudents());
        System.out.println();
        System.out.println(course);

        // Display each exam average for the two students.
        for (int examNum = 1; examNum <= 4; examNum++) {
            System.out.println("The exam average for exam " + examNum + " is: "
                    + course.calcExamAverage(examNum));
        }
        System.out.println();

        // Read four grades, repeating the prompt for grades outside 0-100.
        Scanner input = new Scanner(System.in);
        grades = new double[4];
        for (int i = 0; i < grades.length; i++) {
            System.out.println("Enter a grade for exam " + (i + 1) + ":");
            grades[i] = input.nextDouble();

            while (!(grades[i] >= 0 && grades[i] <= 100)) {
                System.out.println("Enter a grade for exam " + (i + 1) + ":");
                grades[i] = input.nextDouble();
            }
        }

        // Insert the third student between the first two students.
        Student student3 = new Student("3456", "Maria", "Conzatti", grades);
        course.addStudentAtAnyPosition(student3, 1);
        System.out.println();
        System.out.println(course);

        // Display the updated averages for all three students.
        for (int examNum = 1; examNum <= 4; examNum++) {
            System.out.println("The exam average for exam " + examNum + " is: "
                    + course.calcExamAverage(examNum));
        }
        System.out.println();

        // Find the position of the lowest score for each valid exam.
        for (int examNum = 1; examNum <= 4; examNum++) {
            System.out.println("The position of the student with the lowest exam "
                    + examNum + " is: " + course.findLowestExam(examNum));
        }

        // Check exam numbers outside the valid range.
        System.out.println("The position of the student with the lowest exam 0 is: "
                + course.findLowestExam(0));
        System.out.println("The position of the student with the lowest exam 5 is: "
                + course.findLowestExam(5));
        input.close();
    }
}
