/*
Task 4: Circular Queue (Ring Buffer)

Idea:
Use an array with front and rear pointers.
Use modulo (%) to make it circular.
Keep track of size to check if full or empty.

Time Complexity: O(1) for all operations
Space Complexity: O(n)
*/

public class Task4CircularQueue {

    static class CircularQueue {
        private int[] arr;
        private int front;
        private int rear;
        private int size;
        private int capacity;

        public CircularQueue(int capacity) {
            this.capacity = capacity;
            arr = new int[capacity];
            front = 0;
            rear = 0;
            size = 0;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == capacity;
        }

        public void enqueue(int value) {
            if (isFull()) {
                System.out.println("Queue is full");
                return;
            }

            arr[rear] = value;
            rear = (rear + 1) % capacity;
            size++;
        }

        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            int removed = arr[front];
            front = (front + 1) % capacity;
            size--;
            return removed;
        }

        public void printQueue() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }

            int index = front;
            for (int i = 0; i < size; i++) {
                System.out.print(arr[index] + " ");
                index = (index + 1) % capacity;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.print("Queue: ");
        q.printQueue();

        System.out.println("Dequeued: " + q.dequeue());

        System.out.print("Queue after dequeue: ");
        q.printQueue();

        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);

        System.out.print("Final queue: ");
        q.printQueue();
    }
}