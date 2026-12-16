package com.prac.core.problem.companies.jpmc.jul2021;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Optional;
import java.util.Set;

public class CustomLinkedListDemo {

    static class Node {
        private final int value;
        private Node next;

        Node(int value) {
            this.value = value;
        }

        int getValue() {
            return value;
        }
    }

    static class CustomLinkedList {
        private Node head;

        // Add to the end. Returns the new node so it can be shared by another list.
        Node add(int value) {
            ensureAcyclic();

            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
                return newNode;
            }

            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
            return newNode;
        }

        // Search also works on a list that contains a loop.
        Optional<Node> search(int value) {
            Set<Node> visited = identitySet();
            Node current = head;

            while (current != null && visited.add(current)) {
                if (current.value == value) {
                    return Optional.of(current);
                }
                current = current.next;
            }
            return Optional.empty();
        }

        // Delete the first matching value. Requires an acyclic list.
        boolean delete(int value) {
            ensureAcyclic();

            if (head == null) {
                return false;
            }

            if (head.value == value) {
                head = head.next;
                return true;
            }

            Node current = head;
            while (current.next != null) {
                if (current.next.value == value) {
                    current.next = current.next.next;
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        // Connect this list's tail to a node, allowing two lists to share a suffix.
        void connectTailTo(Node target) {
            ensureAcyclic();

            if (head == null || target == null) {
                throw new IllegalArgumentException("List and target node must not be null");
            }

            Node tail = head;
            while (tail.next != null) {
                tail = tail.next;
            }
            tail.next = target;
        }

        // Return the shared node, if one exists. Both lists must be acyclic.
        Optional<Node> findIntersection(CustomLinkedList other) {
            if (other == null) {
                return Optional.empty();
            }

            ensureAcyclic();
            other.ensureAcyclic();

            Node a = head;
            Node b = other.head;

            while (a != b) {
                a = (a == null) ? other.head : a.next;
                b = (b == null) ? head : b.next;
            }

            return Optional.ofNullable(a);
        }

        // Create a loop from the tail to the first node with the given value.
        boolean createLoopTo(int value) {
            ensureAcyclic();

            Node target = head;
            while (target != null && target.value != value) {
                target = target.next;
            }
            if (target == null) {
                return false;
            }

            Node tail = head;
            while (tail.next != null) {
                tail = tail.next;
            }
            tail.next = target;
            return true;
        }

        // Create a circular list by connecting the tail back to the head.
        boolean createCircularLoop() {
            ensureAcyclic();

            if (head == null) {
                return false;
            }

            Node tail = head;
            while (tail.next != null) {
                tail = tail.next;
            }
            tail.next = head;
            return true;
        }

        // Detect any cycle using Floyd's slow/fast pointer algorithm.
        boolean hasLoop() {
            return findLoopStart() != null;
        }

        // True when the cycle starts at the head (tail connects back to head).
        boolean hasCircularLoop() {
            return head != null && findLoopStart() == head;
        }

        private Node findLoopStart() {
            Node slow = head;
            Node fast = head;

            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;

                if (slow == fast) {
                    slow = head;
                    while (slow != fast) {
                        slow = slow.next;
                        fast = fast.next;
                    }
                    return slow;
                }
            }
            return null;
        }

        // Print safely, including lists with loops.
        void printList(String name) {
            System.out.print(name + ": ");

            Set<Node> visited = identitySet();
            Node current = head;

            while (current != null && visited.add(current)) {
                System.out.print(current.value);
                current = current.next;

                if (current != null) {
                    System.out.print(" -> ");
                }
            }

            if (current != null) {
                System.out.print("(back to " + current.value + ")");
            }
            System.out.println();
        }

        private void ensureAcyclic() {
            if (hasLoop()) {
                throw new IllegalStateException(
                        "This operation requires an acyclic list");
            }
        }

        private static Set<Node> identitySet() {
            return Collections.newSetFromMap(new IdentityHashMap<>());
        }
    }

    public static void main(String[] args) {
        // Create two lists that share the same node objects from value 30 onward.
        CustomLinkedList first = new CustomLinkedList();
        first.add(10);
        first.add(20);
        Node sharedNode = first.add(30);
        first.add(40);

        CustomLinkedList second = new CustomLinkedList();
        second.add(5);
        second.add(15);
        second.connectTailTo(sharedNode);

        first.printList("First list");
        second.printList("Second list");

        System.out.println("Search for 20: " + first.search(20).isPresent());
        System.out.println("Delete 20: " + first.delete(20));
        first.printList("First list after delete");

        Optional<Node> intersection = first.findIntersection(second);
        System.out.println("Intersection value: "
                + intersection.map(Node::getValue).orElse(null));

        CustomLinkedList loopList = new CustomLinkedList();
        loopList.add(1);
        loopList.add(2);
        loopList.add(3);
        loopList.createLoopTo(2);
        loopList.printList("Loop list");
        System.out.println("Has loop: " + loopList.hasLoop());
        System.out.println("Has circular loop: " + loopList.hasCircularLoop());

        CustomLinkedList circularList = new CustomLinkedList();
        circularList.add(7);
        circularList.add(8);
        circularList.add(9);
        circularList.createCircularLoop();
        circularList.printList("Circular list");
        System.out.println("Has loop: " + circularList.hasLoop());
        System.out.println("Has circular loop: " + circularList.hasCircularLoop());
    }
}