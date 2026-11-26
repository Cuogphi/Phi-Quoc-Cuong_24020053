package w8;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BinarySearchTree {
    private Node root = null;

    BinarySearchTree(Node root) {
        this.root = root;
    }
}

public class BST {
    public Node createNode(int data) {
        return new Node(data);
    }

    // Kept for compatibility with the original exercise API.
    public Node creatNode(int data) {
        return createNode(data);
    }

    public Node insert(Node root, int x) {
        if (root == null) {
            return createNode(x);
        }

        if (root.data > x) {
            root.left = insert(root.left, x);
        } else if (root.data < x) {
            root.right = insert(root.right, x);
        }

        return root;
    }

    public Node searchNode (Node root, int x){
        if (root = null || root.data == x) return root;

        else if (root.data > x) {
            root.left = searchNode(root,left, x);
        }

        else (root.data < x) {
            root.right = searchNode(root.right, x);
        }

        return root;
    }


    public Node minValueNode (Node root, int x) {
        while (root != null && root.left != null) {
            root = root.left;
        }

        return root;
    }

    public Node deleteNode(Node root, int x) {
        if (root == null) {
            return root;
        }

        if (root.data < x) {
            root.right = deleteNode(root.right, x);
        }

        else if (root.data > x) {
            root.left = deleteNode(root.left, x);
        }


        else {
            if (root.left == null) {
                return root.right;
            }

            else if (root.left == null) {
                return root.left;
            }

            else {
                Node min = minValueNode(root, x);
                root.data = min.data;
                root.right = deleteNode(root.right, x);
            }
        }

    }


}
