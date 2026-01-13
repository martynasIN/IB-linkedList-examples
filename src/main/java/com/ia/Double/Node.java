package com.ia.Double;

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
            // If list is empty the new node becomes the head and the tail
            head = newNode;
            tail = newNode;
        } else {
            // newNode will be added after the tail
            tail.next = newNode;

            // newNode's previous will become the tail
            newNode.previous = tail;

            // newNode will become new tail of the list
            tail = newNode;

            // set the next tail to null
            tail.next = null;
        }
    }

    // display all items in the linked list
    public void displayList() {

        // Node current node set to the head
        Node current = head;

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.println("Items within the list ");

        while (current != null) {
            // Prints each node and then gets the next node
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // display list in reverse order
    public void displayReverseList() {

        Node current = tail;

        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.println("Items within the list (reverse)");

        while (current != null) {
            // Prints each node and then gets the previous node
            System.out.print(current.data + " ");
            current = current.previous;
        }
        System.out.println();
    }
}

