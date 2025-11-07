package tree;

import model.ConversionRecord;

import java.util.*;

public class BinarySearchTree {
    private Node root;
    private int size = 0;

    public BinarySearchTree() {
        this.root = null;
    }

    public void insert(ConversionRecord record) {
        root = insertRec(root, record);
    }

    private Node insertRec(Node node, ConversionRecord record) {
        if (node == null) {
            size++;
            return new Node(record);
        }
        if (record.numeroOriginal() < node.data.numeroOriginal()) {
            node.left = insertRec(node.left, record);
        } else if (record.numeroOriginal() > node.data.numeroOriginal()) {
            node.right = insertRec(node.right, record);
        } else {
            // duplicate key: ignore or update - ignore
        }
        return node;
    }

    public boolean search(int numero) {
        return searchRec(root, numero) != null;
    }

    private Node searchRec(Node node, int numero) {
        if (node == null) return null;
        if (numero == node.data.numeroOriginal()) return node;
        if (numero < node.data.numeroOriginal()) return searchRec(node.left, numero);
        else return searchRec(node.right, numero);
    }

    public List<ConversionRecord> inOrder() {
        List<ConversionRecord> res = new ArrayList<>();
        inOrderRec(root, res);
        return res;
    }

    private void inOrderRec(Node node, List<ConversionRecord> res) {
        if (node == null) return;
        inOrderRec(node.left, res);
        res.add(node.data);
        inOrderRec(node.right, res);
    }

    public List<ConversionRecord> preOrder() {
        List<ConversionRecord> res = new ArrayList<>();
        preOrderRec(root, res);
        return res;
    }

    private void preOrderRec(Node node, List<ConversionRecord> res) {
        if (node == null) return;
        res.add(node.data);
        preOrderRec(node.left, res);
        preOrderRec(node.right, res);
    }

    public List<ConversionRecord> postOrder() {
        List<ConversionRecord> res = new ArrayList<>();
        postOrderRec(root, res);
        return res;
    }

    private void postOrderRec(Node node, List<ConversionRecord> res) {
        if (node == null) return;
        postOrderRec(node.left, res);
        postOrderRec(node.right, res);
        res.add(node.data);
    }

    public List<ConversionRecord> levelOrder() {
        List<ConversionRecord> res = new ArrayList<>();
        if (root == null) return res;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            res.add(n.data);
            if (n.left != null) q.add(n.left);
            if (n.right != null) q.add(n.right);
        }
        return res;
    }

    public int size() { return size; }

    public void printAsciiTree() {
        printAsciiRec(root, 0);
    }

    private void printAsciiRec(Node node, int depth) {
        if (node == null) return;
        printAsciiRec(node.right, depth + 1);
        System.out.println(" " .repeat(depth * 4) + "(" + node.data.numeroOriginal() + ") " + node.data.binario());
        printAsciiRec(node.left, depth + 1);
    }

    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    public boolean isBalanced() {
        return isBalancedRec(root);
    }

    private boolean isBalancedRec(Node node) {
        if (node == null) return true;
        int lh = heightRec(node.left);
        int rh = heightRec(node.right);
        if (Math.abs(lh - rh) > 1) return false;
        return isBalancedRec(node.left) && isBalancedRec(node.right);
    }
}
