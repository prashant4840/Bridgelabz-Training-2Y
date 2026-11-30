package BasicProblems;

public class QueueImp {
    int[] arr = new int[5];
    int front;
    int rear;
    int size;

    public void display() {
        for (int i = front; i < rear; i++) {
            System.out.println(arr[i]);
        }
    }

    public void enQueue(int data) {
        if (rear == arr.length) {
            System.out.println("Queue is full");
            return;
        }
        arr[rear] = data;
        rear++;
        size++;
    }

    public void deQueu() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return;
        }
        int data = arr[front];
        front++;
        size--;
        System.out.println(data + " element removed");
    }

    public static void main(String[] args) {
        QueueImp q1 = new QueueImp();

        q1.enQueue(10);
        q1.enQueue(20);
        q1.enQueue(30);
        q1.enQueue(40);
        q1.enQueue(50);
//        q1.enQueue(60);

        q1.display();

        q1.deQueu();
        q1.deQueu();
        q1.deQueu();
        q1.deQueu();
        q1.deQueu();
//        q1.deQueu();

        q1.display();
    }
}