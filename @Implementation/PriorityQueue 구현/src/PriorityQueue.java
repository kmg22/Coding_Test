
import java.util.*;

public class PriorityQueue<T> {
    private final List<T> heap; // 최소 힙
    private final Comparator<T> comparator;

    public PriorityQueue(Comparator<T> comparator){
        this.heap = new ArrayList<>();
        this.comparator = comparator;
    }

    public void offer(T value){
        heap.add(value);
        siftUp(heap.size() - 1);
    }

    public T poll(){
        if(isEmpty()) return null;

        T result = heap.get(0);
        T last = heap.remove(heap.size() - 1);

        if(!isEmpty()){
            heap.set(0, last);
            siftDown(0);
        }

        return result;
    }

    private void siftUp(int index){
        while(index > 0){
            int parent = (index - 1) / 2;

            if(compare(parent, index) <= 0) break;

            swap(parent, index);
            index = parent;
        }
    }

    private void siftDown(int index){
        while(index*2+1 < heap.size()){
            int left = index*2+1;
            int right = index*2+2;

            int min = left;
            if(right < heap.size() && compare(right, left)<0){
                min = right;
            }

            if(compare(index, min)<=0) break;

            swap(index, min);
            index = min;
        }
    }

    private int compare(int a, int b){
        return comparator.compare(
            heap.get(a), heap.get(b)
        );
    }

    private void swap(int a, int b){
        T temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }

    public T peek(){
        if(isEmpty()) return null;
        return heap.get(0);
    }

    public int size(){
        return heap.size();
    }

    public boolean isEmpty(){
        return heap.isEmpty();
    }

    public static void main(String[] args){
        PriorityQueue<int[]> pq =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1])
            );

        pq.offer(new int[]{1, 30});
        pq.offer(new int[]{2, 10});
        pq.offer(new int[]{3, 20});

        while(!pq.isEmpty()){
            System.out.println(
                Arrays.toString(pq.poll())
            );
        }
    }
}
