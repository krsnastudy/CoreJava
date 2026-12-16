package com.prac.core.problem.companies.jpmc.jul2021;

public class StackUsingArray {
    private final int[] items;
    private int top = -1;

    public StackUsingArray(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        items = new int[capacity];
    }

    public void push(int value) {
        if (top == items.length - 1) {
            throw new IllegalStateException("Stack is full");
        }
        items[++top] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return items[top--];
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public static void main(String[] args) {
        StackUsingArray stack = new StackUsingArray(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top: " + stack.peek()); // 30
        System.out.println("Pop: " + stack.pop());  // 30
        System.out.println("Pop: " + stack.pop());  // 20
        System.out.println("Empty: " + stack.isEmpty()); // false
    }
}