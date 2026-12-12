### PriorityQueue 구현

> 우선순위가 가장 높은 원소를 루트에 두는 이진 힙.

```java
MyPriorityQueue numbers = new MyPriorityQueue();
numbers.offer(30);
numbers.offer(10);
numbers.peek(); // 10
numbers.poll(); // 10

PriorityQueue<String> words = new PriorityQueue<String>(java.util.Comparator.reverseOrder());
words.offer("apple");
words.offer("banana");
words.poll(); // "banana"
```

- 삽입 후 `siftUp()` (부모보다 우선순위가 높으면 교환)
    ```java
    int parent = (index - 1) / 2;
    if (compare(parent, index) <= 0) break; // 부모가 먼저이거나 같은 순위
    swap(parent, index);
    index = parent;
    ```
- 삭제 후 `siftDown()` (마지막 원소를 루트로 옮긴 뒤 더 높은 우선순위의 자식과 비교)
    ```java
    int left = index * 2 + 1;
    int right = index * 2 + 2;
    int min = left;
    if (right < heap.size() && compare(right, left) < 0) {
        min = right;
    }
    if (compare(index, min) <= 0) break;
    swap(index, min);
    index = min;
    ```
- 빈 큐에서 `peek()`, `poll()` 반환값
    - `MyPriorityQueue` (정수 최소 힙) → `-1`
    - `PriorityQueue<T>` (Comparator 기준) → `null`
- `offer()` 분할 상환 O(log n), `poll()` O(log n), `peek()` O(1)
