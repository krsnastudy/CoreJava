package com.prac.core.problem.companies.jpmc.jul2021;

import java.util.NoSuchElementException;
import java.util.Objects;

public class ArrayQueue<T> {
    private static final int DEFAULT_CAPACITY = 8;

    private Object[] elements;
    private final int minCapacity;
    private int front;
    private int size;

    public ArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    public ArrayQueue(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.elements = new Object[initialCapacity];
        this.minCapacity = initialCapacity;
    }

    public void enqueue(T value) {
        Objects.requireNonNull(value, "Queue does not accept null values");

        if (size == elements.length) {
            if (elements.length >= Integer.MAX_VALUE / 2) {
                throw new IllegalStateException("Queue is too large");
            }
            resize(elements.length * 2);
        }

        int insertAt = (front + size) % elements.length;
        elements[insertAt] = value;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        T value = (T) elements[front];
        elements[front] = null; // Allow the removed object to be garbage-collected
        front = (front + 1) % elements.length;
        size--;

        if (elements.length > minCapacity && size <= elements.length / 4) {
            resize(Math.max(minCapacity, elements.length / 2));
        }

        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return (T) elements[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void resize(int newCapacity) {
        Object[] newElements = new Object[newCapacity];

        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(front + i) % elements.length];
        }

        elements = newElements;
        front = 0;
    }

    public static void main(String[] args) {
        ArrayQueue<Integer> queue = new ArrayQueue<>();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front: " + queue.peek());    // 10
        System.out.println("Removed: " + queue.dequeue()); // 10
        System.out.println("Removed: " + queue.dequeue()); // 20
        System.out.println("Size: " + queue.size());       // 1
    }
}