class MyLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // 생성자
    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // 맨 뒤에 노드 추가
    public void append(int data) {
        Node node = new Node(data);

        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }

        size++;
    }

    // 특정 값을 가진 첫 번째 노드 삭제
    public void remove(int data) {
        Node curr = head;
        Node prev = null;

        while (curr != null) {
            if (curr.data == data) {

                if (curr == head) {
                    head = curr.next;
                } else {
                    prev.next = curr.next;
                }

                if (curr == tail) {
                    tail = prev;
                }

                size--;
                return;
            }

            prev = curr;
            curr = curr.next;
        }
    }

    // 리스트가 비어 있는지 확인
    public boolean isEmpty() {
        return size == 0;
    }

    // 노드 개수 반환
    public int size() {
        return size;
    }

    // 전체 노드 출력
    public void print() {
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }

        System.out.println();
    }
}