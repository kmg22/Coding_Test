[[lv.2] #92341 주차요금 계산](https://school.programmers.co.kr/learn/courses/30/lessons/92341)
---

- hashmap
- 누적값 관리
    ```
    // 등장 횟수 증가
    map.merge(key, 1, Integer::sum);

    // 누적합
    map.merge(key, value, Integer::sum);

    // 최댓값 관리
    map.merge(key, value, Integer::max);

    // 최솟값 관리
    map.merge(key, value, Integer::min);
    ```
- 해시맵 키값 정렬
    ```
    List<String> keys = new ArrayList<>(cum.keySet());
    Collections.sort(keys);
    ```