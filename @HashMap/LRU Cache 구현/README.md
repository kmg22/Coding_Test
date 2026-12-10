### LRU Cache 구현
>  캐시 용량을 초과하면 가장 오랫동안 사용하지 않은 데이터를 제거. (get과 put은 평균 O(1)로 구현)

```
LRUCache cache = new LRUCache(2);

cache.put(1, 10);
cache.put(2, 20);
cache.get(1);      // 10
cache.put(3, 30);  // 2번 제거
cache.get(2);      // -1
```

- `new LinkedHashMap<>(initialCapacity, loadFactor, accessOrder)` \
-> accessOrder : **(true) 데이터 접근한 순서 유지** | (false) 데이터 처음 삽입된 순서(기본값) \
-> ` map.keySet().iterator().next()` 가장 오래 사용하지 않은 key 찾기

