import java.util.*;

class MyHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Node<K, V>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.table = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public void put(K key, V value) {
        int index = getIndex(key);
        Node<K,V> current = table[index];
        
        // 값 갱신
        while(current != null){
            if(Objects.equals(current.key, key)){
                current.value = value;
                return;
            }
            current = current.next;
        }

        // 새로운 노드 삽입
        Node<K,V> newNode = new Node<>(key, value);
        newNode.next = table[index]; // 버킷의 맨 앞에 삽입
        table[index] = newNode;

        size++;

        if(size > table.length*LOAD_FACTOR){
            resize();
        }
    }

    private int getIndex(K key) {
        int hash = Objects.hashCode(key);
        return Math.floorMod(hash, table.length);
    }

    public V get(K key) {
        int index = getIndex(key);
        Node<K,V> current =  table[index];

        while(current != null){
            if(Objects.equals(current.key, key)){
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public V remove(K key) {
        int index = getIndex(key);
        Node<K,V> current = table[index];
        Node<K,V> prev = null;

        while(current != null){
            if(Objects.equals(current.key, key)){
                
                if(prev == null){
                    table[index] = current.next;
                }else{
                    prev.next = current.next;
                }

                size--;
                return current.value;
            }

            prev = current;
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(K key) {
        int index = getIndex(key);
        Node<K,V> current = table[index];

        while(current != null){
            if(Objects.equals(current.key, key)){
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty(){
        return size==0;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] oldTable = table;

        table = (Node<K, V>[]) new Node[oldTable.length * 2];

        for (Node<K, V> head : oldTable) {
            Node<K, V> current = head;

            while (current != null) {
                // 기존 연결 정보 보관
                Node<K, V> next = current.next;

                // 새로운 배열 기준으로 인덱스 계산
                int index = getIndex(current.key);

                // 새로운 버킷에 연결
                current.next = table[index];
                table[index] = current;

                current = next;
            }
        }
    }

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value){
            this.key = key;
            this.value = value;
        }
    }
}