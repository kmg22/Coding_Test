### 올바른 괄호
>  괄호 문자열이 올바르게 구성되어 있는지 확인

```
입력: "{[()]}"
출력: true

입력: "([)]"
출력: false
```

- stack
- 시간복잡도 : O(N)
-  `Stack<Character> stack = new Stack<>();` 대신 ` Deque<Character> stack = new ArrayDeque<>();` \
-> Stack은 레거시 클래스이며 동기화에 따른 오버헤드 존재. 단일 스레드 환경에서는 ArrayDeque가 효율적