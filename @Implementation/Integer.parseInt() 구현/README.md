### Integer.parseInt() 구현

> 부호가 있는 10진 문자열을 `int`로 변환.

```java
App.parseInt("-10");        // -10
App.parseInt("+42");        // 42
App.parseInt("-2147483648"); // Integer.MIN_VALUE
App.parseInt("2147483648");  // NumberFormatException
```

- 부호 처리 후 `i == str.length()` 검사 (`"+"`, `"-"` 거부)
- 숫자 누적과 범위 검사
    ```java
    if (c < '0' || c > '9') {
        throw new NumberFormatException();
    }

    result = result * 10 + (c - '0'); // long에 누적
    long signed = result * sign;
    if (signed > Integer.MAX_VALUE || signed < Integer.MIN_VALUE) {
        throw new NumberFormatException();
    }
    ```
    - `2147483648` → `long`에 누적 → 부호 적용 후 `-2147483648` 허용
