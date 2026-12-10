/**
 * Title: The Course Class<
 * 
 * Description: This class models a Course and is capable of storing references 
 * to Student objects. Students can be inserted in the course and the number of students
 * in the course can be determined. The average for a given exam can be calculated, the 
 * position of the Student with the lowest score for a given exam can be determined and 
 * the students at a given position can be returned.
 *
 * @author Achilles Weinreb
 *
 */
public class Course 
{
    //instance variables
    private Student[] students;
    private int numStudents;

    /**
     * Name: Default constructor
     * Description: Creates storage for at most 30 students and sets the number of
     * students in the course to 0.
     */
    public Course()
    {
        students = new Student[30];
        numStudents = 0;
    }

    /**
     * Name: getNumStudents
     * Description: Returns the number of students currently in the course.
     * @return numStudents
     */
    public int getNumStudents()
    {
        return numStudents;
    }

    /**
     * Name: addStudentAtAnyPosition
     * Description: Adds a student to the course if there's room.  If the course is full, 
     * it doesn't do anything.  Appropriate elements should be shifted and the student 
     * should be added at the position specified in the parameter.  The position parameter 
     * should be validated first; if it's negative or more than the number of students, 
     * the student should be placed immediately to the right of the other objects.
     * @param newStudent - a reference to the student to be added 
     * @param pos - an integer indicating where the new Student should be added
     */
    public void addStudentAtAnyPosition(Student newStudent, int pos)
    {
        // Validate the position and shift students to make room.
        if(numStudents < students.length)
        {
            if(pos < 0 || pos > numStudents)
                pos = numStudents;

            for(int i = numStudents; i > pos; i--)
            {
                students[i] = students[i - 1];
            }

            students[pos] = newStudent;
            numStudents++;
        }
    }

    /**
     * Name: calcExamAverage
     * Description: Calculates the average for a particular exam.
     * @param examNum - the exam number to calculate the average for
     * @return the average for the specified exam
     */
    public double calcExamAverage(int examNum){
        if(examNum >= 1 && examNum <= 4 && numStudents > 0)
        {
            examNum--;
            double average = 0;

            // Add this exam's score for each student.
            for(int i = 0; i < numStudents; i++)
            {
                double[] exams = students[i].getExams();
                average = average + exams[examNum];
            }

            average = average / numStudents;
            return average;
        }
        else
            return -1.0;
    }

    /**
     * Name: findLowestExam
     * Description: Determines the index of the student in the students array with the lowest score 
     * for a particular exam. 
     * 
     * @param examNum - an integer representing the exam number to find the lowest 
     * exam score for 
     * @return the index of the student with the lowest exam score for the 
     * specified exam
     */
    public int findLowestExam(int examNum)
    {
        if(examNum >= 1 && examNum <= 4 && numStudents > 0){
            examNum--;
            int lowestStudent = 0;
            double[] exams = students[0].getExams();
            double lowest = exams[examNum];

            // Compare the remaining students to the lowest score found.
            for(int i = 1; i < numStudents; i++)
            {
                exams = students[i].getExams();
                if(exams[examNum] < lowest)
                {
                    lowest = exams[examNum];
                    lowestStudent = i;
                }
            }

            return lowestStudent;
        }
        else
            return -1;
    }

    /**
     * Name: toString method 
     * Description: Returns a String representing the state of the Course.
     * @return a reference to a string containing all the students in
     * the course
     */
    public String toString()
    {
        String courseInfo = new String();
        for(int i = 0; i < numStudents; i++)
        {
            courseInfo = courseInfo + students[i].toString() + "\n";
        }
        return courseInfo;
    }
}
