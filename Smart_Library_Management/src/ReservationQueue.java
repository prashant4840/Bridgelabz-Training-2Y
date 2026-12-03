public class ReservationQueue {

    private class Node {
        String studentName;
        Node next;

        Node(String studentName) {
            this.studentName = studentName;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    public void joinWaitlist(String studentName) {
        Node newNode = new Node(studentName);

        if (front == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public String allocateBook() {
        if (front == null) {
            return null;
        }

        String studentName = front.studentName;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return studentName;
    }

    public void displayWaitlist() {
        Node current = front;

        System.out.print("Current Waitlist: ");

        while (current != null) {
            System.out.print(current.studentName);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}
