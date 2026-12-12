### HashMap 구현

> 해시로 버킷을 선택하고 연결 리스트로 충돌 처리.

```java
MyHashMap<String, Integer> map = new MyHashMap<>();
map.put("apple", 10);
map.put("apple", 20);
map.get("apple");    // 20
map.remove("apple"); // 20
map.get("apple");    // null
```

- 버킷 계산과 키 비교
    ```java
    int hash = Objects.hashCode(key);               // null 키 → 0
    int index = Math.floorMod(hash, table.length); // 음수 해시도 유효한 인덱스로 변환
    ```
    - 같은 버킷 안에서 `Objects.equals(current.key, key)`로 키 구분
- 크기 확장 (`size > table.length * 0.75`일 때 버킷 배열을 두 배로 확장)
    ```java
    Node<K, V> next = current.next;    // 기존 체인의 다음 노드 보관
    int index = getIndex(current.key); // 새 배열 길이로 인덱스 재계산
    current.next = table[index];
    table[index] = current;           // 새 버킷의 맨 앞에 연결
    current = next;
    ```
- `@SuppressWarnings("unchecked")` → 제네릭 버킷 배열 캐스팅 경고 억제
