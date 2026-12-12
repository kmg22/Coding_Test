
import java.util.*;

public class MyPriorityQueue {
    private int[] heap; // 최소 힙
    private int size = 0;

    public MyPriorityQueue(){
        this.heap = new int[16];
    }

    public void offer(int value){
        if(size == heap.length){
            heap = Arrays.copyOf(heap, heap.length * 2);
        }

        heap[size] = value;
        size++;

        siftUp(size - 1);
    }

    public int poll(){
        if(isEmpty()) return -1;

        int result = heap[0];

        heap[0] = heap[size - 1];
        size--;

        siftDown(0);

        return result;
    }

    private void siftUp(int index){
        while(index > 0){
            /*
                   0
                 1   2
                3 4 5 6
            */
            int parent = (index - 1) / 2;

            if(heap[parent] <= heap[index]) break;

            swap(parent, index);
            index = parent;
        }
    }

    private void siftDown(int index){
        while(index * 2 + 1 < size){
            // 자식 존재하는 경우
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            
            // 가장 값이 작은 자식
            int min = left;
            if(right < size && heap[right] < heap[left]){
                min = right;
            }

            if(heap[index] <= heap[min]) break;

            swap(index, min);
            index = min;
        }
    }

    private void swap(int a, int b){
        int temp = heap[a];
        heap[a] = heap[b];
        heap[b] = temp;
    }

    public int peek(){
        if(isEmpty()) return -1;
        return heap[0];
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void print(){
        for(int i = 0; i < size; i++){
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        MyPriorityQueue pq = new MyPriorityQueue();

        pq.offer(30);
        pq.offer(10);
        pq.offer(20);
        pq.offer(5);

        pq.print(); // 5 10 20 30

        System.out.println(pq.peek()); // 5
        System.out.println(pq.poll()); // 5
        System.out.println(pq.poll()); // 10
        System.out.println(pq.size()); // 2
    }
}
