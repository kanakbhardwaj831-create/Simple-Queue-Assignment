
public class Queue {

    int size = 5;
    int arr[] = new int[size];

    int front = -1;
    int rear = -1;

    // Enqueue - Insert element
    void enqueue(int value) {

        if (rear == size - 1) {
            System.out.println("Queue is Full");
        } else {
            if (front == -1) {
                front = 0;
            }

            rear++;
            arr[rear] = value;

            System.out.println(value + " inserted");
        }
    }

    // Dequeue - Delete element
    void dequeue() {

        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println(arr[front] + " deleted");
            front++;
        }
    }

    // Display Front Element
    void showFront() {

        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front: " + arr[front]);
        }
    }

    // Display Rear Element
    void showRear() {

        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Rear: " + arr[rear]);
        }
    }

    // Main Method
    public static void main(String[] args) {

        Queue q = new Queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.showFront();
        q.showRear();

        q.dequeue();

        q.showFront();
    }
}
