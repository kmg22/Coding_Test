### StringBuilder 구현

> 확장 가능한 `char[]`를 사용하는 문자열 버퍼.

```java
MyStringBuilder builder = new MyStringBuilder();
builder.append("ab").append('c');
builder.length();     // 3
builder.reverse();
builder.toString();   // "cba"
builder.clear();
builder.length();     // 0
```

- 버퍼 확장 (`required`는 추가 후 필요한 전체 길이)
    ```java
    if (required < buffer.length) return;
    int newCapacity = Math.max(buffer.length * 2, required);
    buffer = Arrays.copyOf(buffer, newCapacity);
    ```
- `append()`의 `return this` → `builder.append("ab").append('c')`처럼 연속 호출
- `reverse()`는 인덱스 `0`과 `size - 1`부터 중앙까지 교환
- `clear()` 후 버퍼 재사용
    ```java
    public void clear() {
        size = 0; // 사용 길이만 초기화
    }

    public String toString() {
        return new String(buffer, 0, size); // 사용 중인 범위만 변환
    }
    ```
