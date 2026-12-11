### BST 구현

> 작은 값은 왼쪽, 큰 값은 오른쪽에 저장하는 이진 탐색 트리. (중복 값은 한 번만 저장)

```java
BST tree = new BST();
tree.insert(5);
tree.insert(3);
tree.insert(7);
tree.search(3); // true
tree.remove(5);
tree.print();   // 3 7
```

- 중위 순회
    ```java
    private void inorder(Node node){
        if(node == null) return;

        inorder(node.left);
        System.out.print(node.value+" ");
        inorder(node.right);
    }
    ```
- 삽입, 탐색, 삭제 \
평균 시간복잡도 O(h)\
최악 시간복잡도 O(n) (한쪽으로 치우쳐진 경우)
