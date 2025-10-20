import java.util.Stack;

public class AVLTree {
    class Node {
        String key;
        Node left, right;
        int height;
        Node(String item) {
            key = item;
            left = right = null;
            height = 1;
        }
    }

    Node root;

    int height(Node node) {
        if (node == null) return 0;
        return node.height;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    Node rightRotate(Node y) {
        return null; // Placeholder
    }

    Node leftRotate(Node x) {
        return null; // Placeholder
    }

    int getBalance(Node node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

    Node insert(Node node, String key) {
        return null; // Placeholder
    }

    public void insert(String key) {
        root = insert(root, key);
    }

    Node minValueNode(Node node) {
        return null; // Placeholder
    }

    Node delete(Node root, String key) {
        return null; // Placeholder
    }

    public void delete(String key) {
        root = delete(root, key);
    }

    public void inOrder() {
        inOrder(root);
    }

    private void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.key + " ");
            inOrder(root.right);
        }
    }

    public void stackInOrder() {
        // Placeholder for stack-based traversal
    }

    public boolean search(String key) {
        return false; // Placeholder
    }
}