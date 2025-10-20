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
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;
        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;
        return y;
    }

    int getBalance(Node node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

    Node insert(Node node, String key) {
        if (node == null) return new Node(key);
        if (key.compareTo(node.key) < 0) {
            node.left = insert(node.left, key);
        } else if (key.compareTo(node.key) > 0) {
            node.right = insert(node.right, key);
        } else {
            return node; // No duplicates
        }
        node.height = 1 + max(height(node.left), height(node.right));
        int balance = getBalance(node);
        if (balance > 1 && key.compareTo(node.left.key) < 0) return rightRotate(node);
        if (balance < -1 && key.compareTo(node.right.key) > 0) return leftRotate(node);
        if (balance > 1 && key.compareTo(node.left.key) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && key.compareTo(node.right.key) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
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
        Node current = root;
        while (current != null) {
            if (key.compareTo(current.key) == 0) return true;
            else if (key.compareTo(current.key) < 0) current = current.left;
            else current = current.right;
        }
        return false;
    }
}