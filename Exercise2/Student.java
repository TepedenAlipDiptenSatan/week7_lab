/**
 * Student class
 * Represents a student and their assignment grade
 *
 * Name Kerem Dündar
 * Student ID 250446034
 * Date 30 11 2026
 */
public class Student {

    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}
