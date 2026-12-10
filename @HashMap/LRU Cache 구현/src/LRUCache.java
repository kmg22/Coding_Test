import java.util.*;

public class LRUCache {
    private final int capacity;
    private final LinkedHashMap<Integer, Integer> map;

    public LRUCache(int capacity){
        this.capacity = capacity;
        this.map = new LinkedHashMap<>(16, 0.75f, true);
    }

    public void put(int key, int value){
        // 추가 또는 갱신 시 맨 뒤로 이동
        map.put(key, value);

        if(map.size() > capacity){
            int oldest = map.keySet().iterator().next();
            map.remove(oldest);
        }
    }

    public int get(int key){
        // 조회 시 자동으로 맨 뒤로 이동
        return map.getOrDefault(key, -1);
    }

    public void remove(int key){
        map.remove(key);
    }

    public int size(){
        return map.size();
    }


    private static void main(String[] args){
        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.get(1);      // 10
        cache.put(3, 30);  // 2번 제거
        cache.get(2);      // -1
    }
}
