public class BST {

    private static class Node{
        int value;
        Node left;
        Node right;

        Node(int value){
            this.value = value;
        }
    }

    private Node root;
    private int size;

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node node, int value){
        if(node == null){
            size++;
            return new Node(value);
        }

        if(value < node.value){
            node.left = insert(node.left, value);
        }else if(value > node.value){
            node.right = insert(node.right, value);
        }

        return node;
    }

    public void remove(int value) {
        if(!search(value)) return;

        root = remove(root, value);
        size--;
    }

    private Node remove(Node node, int value){
        if(node == null) return null;

        if(value < node.value){
            node.left = remove(node.left, value);
        }else if(value > node.value){
            node.right = remove(node.right, value);
        }else{
            // 자식 개수 : 0~1
            if(node.left == null) return node.right;
            if(node.right == null) return node.left;

            // 자식 개수 : 2
            Node min = node.right;
            while(min.left != null){
                min = min.left;
            }

            node.value = min.value;
            node.right = remove(node.right, min.value);
        }
        return node;
    }

    public boolean search(int value) {
        Node current = root;

        while(current != null){
            if(value == current.value) return true;

            if(value < current.value){
                current = current.left;
            }else{
                current = current.right;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size==0;
    }

    public void print() {
        // 중위순회
        inorder(root);
        
        System.out.println();
    }

    private void inorder(Node node){
        if(node == null) return;

        inorder(node.left);
        System.out.print(node.value+" ");
        inorder(node.right);
    }
}