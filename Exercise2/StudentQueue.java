/**
 * StudentQueue class
 * Queue that stores students waiting to be graded
 *
 * Name Kerem Dündar
 * Student ID 250446034
 * Date 30 11 2026
 */
public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(Student s) {
        Node newNode = new Node(s);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }

        Student student = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return student;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
