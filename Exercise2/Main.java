/**
 * Main class
 * Tests the student assignment management system
 *
 * Name Kerem Dündar
 * Student ID 250446034
 * Date 30 11 2026
 */
public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student ali = new Student(24444001, "Ali", 0);
        Student ayse = new Student(24444002, "Ayse", 0);
        Student mehmet = new Student(24444003, "Mehmet", 0);
        Student zeynep = new Student(24444004, "Zeynep", 0);
        Student can = new Student(24444005, "Can", 0);

        studentList.insertEnd(ali);
        studentList.insertEnd(ayse);
        studentList.insertEnd(mehmet);
        studentList.insertEnd(zeynep);
        studentList.insertEnd(can);

        waitingQueue.enqueue(ali);
        waitingQueue.enqueue(ayse);
        waitingQueue.enqueue(mehmet);
        waitingQueue.enqueue(zeynep);
        waitingQueue.enqueue(can);

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");

        Student graded = waitingQueue.dequeue();
        studentList.updateGrade(graded.studentId, 80);
        System.out.println(graded.name + " graded: " + graded.grade);

        graded = waitingQueue.dequeue();
        studentList.updateGrade(graded.studentId, 95);
        System.out.println(graded.name + " graded: " + graded.grade);

        graded = waitingQueue.dequeue();
        studentList.updateGrade(graded.studentId, 65);
        System.out.println(graded.name + " graded: " + graded.grade);

        waitingQueue.display();

        System.out.println("\n--- Search Student ---");

        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\n--- Delete Student ---");

        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student 24444005 could not be found.");
        }

        studentList.displayForward();

        studentList.selectionSort();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.displayForward();

        studentList.insertionSort();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.displayForward();
    }
}
