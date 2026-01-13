package com.ia.single;

public class Node {

    // instance variable to store the data
    private int data;

    // instance variable to store the pointer
    private Node pointer;

    // default constructor
    public Node() {
    }

    public Node(int d) {
        data = d;
        pointer = null;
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
            tail.pointer = newNode;

            // newNode will become new tail of the list
            tail = newNode;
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
            // Prints each node and then gets the next node using the pointer
            System.out.print(current.data + " ");
            current = current.pointer;
        }
    }
}
