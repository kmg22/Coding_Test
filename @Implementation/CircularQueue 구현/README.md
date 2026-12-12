### CircularQueue 구현

> 고정 크기 배열을 원형으로 사용하는 FIFO 큐.

```java
CircularQueue queue = new CircularQueue(2);
queue.enqueue(10);
queue.enqueue(20);
queue.dequeue(); // 10
queue.enqueue(30);
queue.peek();    // 20
queue.print();   // 20 30
```

- 인덱스 순환 (`front`는 꺼낼 위치, `rear`는 넣을 위치)
    ```java
    rear = (rear + 1) % capacity;   // enqueue 후 이동
    front = (front + 1) % capacity; // dequeue 후 이동
    // capacity가 2일 때 인덱스 이동: 0 → 1 → 0
    ```
- 빈 큐와 가득 찬 큐 구분 (`front == rear`는 두 경우 모두 가능)
    ```java
    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
    ```
- `enqueue`, `dequeue`, `peek` 시간복잡도 O(1)
