package com.ia.Double;

public class DoubleMain {
    public static void main(String[] args) {

        Node doubleLinkedList = new Node();

        // add items to list
        doubleLinkedList.addNode(1);
        doubleLinkedList.addNode(2);
        doubleLinkedList.addNode(3);
        doubleLinkedList.addNode(4);
        doubleLinkedList.addNode(5);
        doubleLinkedList.addNode(6);
        doubleLinkedList.addNode(7);
        doubleLinkedList.addNode(8);
        doubleLinkedList.addNode(9);

        // display items in the list
        doubleLinkedList.displayList();
        doubleLinkedList.displayReverseList();
    }




}
