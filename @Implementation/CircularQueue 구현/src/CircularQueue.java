
import java.util.*;

public class CircularQueue {
    private final int capacity;
    private final int[] queue;

    private int front = 0;
    private int rear = 0;
    private int size = 0;

    public CircularQueue(int capacity){
        if(capacity <= 0){
            throw new IllegalArgumentException(
                "Capacity must be positive"
            );
        }

        this.capacity = capacity;
        this.queue = new int[capacity];
    }

    public void enqueue(int value){
        if(isFull()){
            throw new IllegalStateException("Queue is full");
        }

        queue[rear] = value;
        rear = (rear + 1) % capacity;
        size++;
    }

    public int dequeue(){
        if(isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }

        int value = queue[front];
        front = (front + 1) % capacity;
        size--;

        return value;
    }

    public int peek(){
        if(isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }

        return queue[front];
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == capacity;
    }

    public int size(){
        return size;
    }

    public void print(){
        for(int i = 0; i < size; i++){
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args){
        CircularQueue queue = new CircularQueue(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.print(); // 10 20 30

        System.out.println(queue.isFull()); // true
        System.out.println(queue.dequeue()); // 10

        queue.enqueue(40);

        queue.print(); // 20 30 40

        System.out.println(queue.peek()); // 20
        System.out.println(queue.size()); // 3
    }
}
