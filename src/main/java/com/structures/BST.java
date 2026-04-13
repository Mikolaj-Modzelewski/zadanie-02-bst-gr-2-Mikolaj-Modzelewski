package com.structures;

import java.util.NoSuchElementException;
import java.util.ArrayList;
import java.util.List;

public class BST {

    private static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public BST() {
        this.root = null;
    }

    public void insert(int key) {
        root = insertHelper(root, key);
    }

    private Node insertHelper(Node node, int key) {
        // If encountered empty leaf, fill
        if (node == null) {
            return new Node(key);
        }

        // Traverse tree
        if (key < node.value) {
            node.left = insertHelper(node.left, key);
        } else if (key > node.value) {
            node.right = insertHelper(node.right, key);
        }

        // Return modified branch
        return node;
    }

    public void delete(int key) {
        root = deleteHelper(root, key);
    }
    
    private int findMin(Node root) {
        int minValue = root.value;
        while (root.left != null) {
            minValue = root.left.value;
            root = root.left;
        }

        return minValue;
    }

    private Node deleteHelper(Node node, int key) {
        // Throw error on no match
        if (node == null) {
        throw new NoSuchElementException("Key not found");
        }

        if (key < node.value) { // If key is smaller, traverse left branch
            node.left = deleteHelper(node.left, key);
        } else if (key > node.value) { // If key is larger, traverse left branch
            node.right = deleteHelper(node.right, key);
        } else { // If match, procede with deletion
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            } else {
                node.value = findMin(node.right);
                node.right = deleteHelper(node.right, node.value);
            }
        }

        return node;
    }

    public Iterable<Integer> bfs() {
        List<Integer> result = new ArrayList<>();
        // Return empty result if empty root
        if (root == null) {
            return result;
        }

        // Initialise and enqueue root
        Queue<Node> queue = new Queue<>();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            // Dequeue and append to result
            Node node = queue.dequeue();
            result.add(node.value);
            
            // Enqueue children
            if (node.left != null) {
                queue.enqueue(node.left);
            }
            if (node.right != null) {
                queue.enqueue(node.right);
            }
        }
        
        return result;
    }
}