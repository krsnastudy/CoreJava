package com.prac.core.problem.companies.CTS.may2021;

import java.util.*;

public class LinkedListLoop {

    static class Node {
        int data; Node next;
        Node(int data) { this.data = data; }
    }

    // 1) HashSet: O(n) time, O(n) space
    static boolean hasLoopHashSet(Node head) {
        Set<Node> seen = new HashSet<>();
        for (Node cur = head; cur != null; cur = cur.next)
            if (!seen.add(cur)) return true;          // add() false => visited before
        return false;
    }

    // 2) Floyd's tortoise & hare: O(n) time, O(1) space  <-- the expected answer
    static boolean hasLoop(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;                          // 1 step
            fast = fast.next.next;                     // 2 steps
            if (slow == fast) return true;             // met inside the cycle
        }
        return false;                                  // fast hit null => no cycle
    }

    // 3) Find the node where the loop starts
    static Node findLoopStart(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;                           // restart one pointer at head
                while (slow != fast) {                 // move both 1 step: they meet at loop start
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }

    // 4) Length of the loop
    static int loopLength(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                int len = 1;
                for (Node n = slow.next; n != slow; n = n.next) len++;
                return len;
            }
        }
        return 0;
    }

    // 5) Remove the loop
    static void removeLoop(Node head) {
        Node start = findLoopStart(head);
        if (start == null) return;
        Node n = start;
        while (n.next != start) n = n.next;            // last node of the loop
        n.next = null;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = head.next;          // 4 -> back to 2

        System.out.println("Has loop: " + hasLoop(head));             // true
        System.out.println("Loop starts at: " + findLoopStart(head).data); // 2
        System.out.println("Loop length: " + loopLength(head));       // 3
        removeLoop(head);
        System.out.println("After removal: " + hasLoop(head));        // false
    }
}