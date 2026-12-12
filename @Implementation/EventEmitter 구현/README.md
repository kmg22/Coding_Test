### EventEmitter 구현

> 이벤트 이름별 리스너 등록과 등록 순서대로 호출.

```java
EventEmitter emitter = new EventEmitter();
Listener listener = data -> System.out.println(data);

emitter.on("message", listener);
emitter.emit("message", "hello"); // hello
emitter.off("message", listener);
emitter.emit("message", "world"); // 출력 없음
```

- 이벤트별 리스너 목록 생성과 등록
    ```java
    events.computeIfAbsent(event, key -> new ArrayList<>())
          .add(listener);
    ```
- `emit()` 중 리스너 추가·제거에 대비해 목록을 복사
    ```java
    for (Listener listener : new ArrayList<>(listeners)) {
        listener.execute(data); // 순회 시작 시점의 리스너만 호출
    }
    ```
- `off(event, listener)`에는 `on()` 때 등록한 리스너 객체 전달
