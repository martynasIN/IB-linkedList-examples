package com.ia.single;

public class LinkedListMain {
    public static void main(String[] args) {

        Node singleLinkedList = new Node();

        // add items to list
        singleLinkedList.addNode(1);
        singleLinkedList.addNode(2);
        singleLinkedList.addNode(3);
        singleLinkedList.addNode(4);
        singleLinkedList.addNode(5);
        singleLinkedList.addNode(6);
        singleLinkedList.addNode(7);
        singleLinkedList.addNode(8);
        singleLinkedList.addNode(9);

        // display items in the list
        singleLinkedList.displayList();
    }

}
