package com.structures;

import java.util.NoSuchElementException;

public class Queue<A> {

    private static class Node<A> {
        A value;
        Node<A> next;

        Node(A value) {
            this.value = value;
            this.next = null;
        }
    }

    private Node<A> head;

    public Queue() {
        this.head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void enqueue(A value) {
        Node<A> newNode = new Node<>(value);

        // If no elements, enque newNode as head
        if (isEmpty()) {
            head = newNode;
            return;
        }

        Node<A> node = head; // Save node for traversal
        
        while (node.next != null) {
            node = node.next; // Traverse until the end
        }
        node.next = newNode; // Enqueue the node
    }

    public A dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue empty");
        } else {
            A tbd = head.value; // Save vaule of deleted element
            head = head.next; // Change head to following element
            return tbd;
        }
    }
}
