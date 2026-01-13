package com.ia.circular;

public class Node {

    // instance variable to store the data
    private int data;

    // instance variables to store previous and next nodes
    private Node previous;
    private Node next;

    // default constructor
    public Node() {
    }

    public Node(int d) {
        data = d;
    }

    public Node head = null;
    public Node tail = null;

    public void addNode(int data) {
        // Create a new node
        Node newNode = new Node(data);

        // Checks if the list is empty
        if (head == null) {
            head = newNode;
            tail = newNode;

            // make it circular
            head.previous = tail;
            tail.next = head;
        } else {
            // add after tail
            tail.next = newNode;
            newNode.previous = tail;

            // new node becomes tail
            tail = newNode;

            // close the circle
            tail.next = head;
            head.previous = tail;
        }
    }

    // display all items in the linked list
    public void displayList() {
        Node current = head;

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.println("Items within the list ");

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);

        System.out.println();
    }
}

