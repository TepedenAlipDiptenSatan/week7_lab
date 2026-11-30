/**
 * StudentDoublyList class
 * Doubly linked list that stores all student records
 *
 * Name Kerem Dündar
 * Student ID 250446034
 * Date 30 11 2026
 */
public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minNode = current;
            Node nextNode = current.next;

            while (nextNode != null) {
                if (nextNode.data.grade < minNode.data.grade) {
                    minNode = nextNode;
                }
                nextNode = nextNode.next;
            }

            // swap the student data of current and minimum node
            Student temp = current.data;
            current.data = minNode.data;
            minNode.data = temp;

            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Node previous = current.prev;

            while (previous != null && previous.data.grade > current.data.grade) {
                Student temp = previous.data;
                previous.data = current.data;
                current.data = temp;

                previous = previous.prev;
            }

            current = current.next;
        }
    }
}
