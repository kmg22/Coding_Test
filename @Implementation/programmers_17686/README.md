[[lv.2] #17686 [3차]파일명 정렬](https://school.programmers.co.kr/learn/courses/30/lessons/17686)
---

- 문자열 추출
    ```
    // head
    int start=0;
    while(!Character.isDigit(file.charAt(start))){
        start++;
    }
    this.head = file.substring(0, start);

    // number
    int end=0;
    while(end<file.length() && Character.isDigit(file.charAt(end)) && end-start<5){
        end++;
    }
    this.number = Integer.parseInt(file.substring(start,end));
    ```
- tail에 해당하는 부분은 정렬의 의미가 크게 없기에 생략 가능
- 배열 다중 정렬
    ```
    Arrays.sort(arr, (a,b)->{
        // head 비교
        // number 비교
    });
    ```

- 문자열 비교
    ```
    a.compareTo(b);           // 대소문자 구분
    a.compareToIgnoreCase(b); // 대소문자 무시
    ```