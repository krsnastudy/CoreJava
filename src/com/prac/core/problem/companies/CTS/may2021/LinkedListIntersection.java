package com.prac.core.problem.companies.CTS.may2021;

public class LinkedListIntersection {

    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    static void printList(String name, Node head) {
        System.out.print(name + ": ");
        for (Node current = head; current != null; current = current.next) {
            System.out.print(current.value);
            if (current.next != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    static Node findIntersection(Node headA, Node headB) {
        Node a = headA;
        Node b = headB;

        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }

        return a;
    }

    public static void main(String[] args) {
        Node shared = new Node(8);
        shared.next = new Node(10);

        Node headA = new Node(3);
        headA.next = new Node(7);
        headA.next.next = shared;

        Node headB = new Node(5);
        headB.next = shared;

        printList("List A", headA);
        printList("List B", headB);

        Node intersection = findIntersection(headA, headB);

        if (intersection != null) {
            System.out.println("Intersection at node with value: " + intersection.value);
        } else {
            System.out.println("No intersection");
        }
    }
}