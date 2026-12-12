### Heap Sort 구현

> 최대 힙의 루트를 뒤에서부터 배치하는 제자리 정렬.

```java
int[] numbers = {4, 10, 3, 5, 1};
HeapSort.sort(numbers); // [1, 3, 4, 5, 10]
```

- 최대 힙 생성 (마지막 부모부터 거꾸로)
    ```java
    for (int i = N / 2 - 1; i >= 0; i--) {
        siftDown(arr, i, N);
    }
    ```
- 루트의 최댓값 배치 후 힙 복구
    ```java
    for (int i = N - 1; i > 0; i--) {
        swap(arr, 0, i);      // arr[i]에 최댓값 확정
        siftDown(arr, 0, i); // [0, i) 범위만 복구
    }
    ```
- `siftDown()`에서 두 자식 중 큰 값과 비교·교환
- 시간복잡도 O(n log n), 추가 공간복잡도 O(1)
