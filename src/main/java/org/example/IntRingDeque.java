package org.example;

public class IntRingDeque {
    private final int[] data;
    private final int capacity;
    private int head;
    private int tail;
    private int size;

    public IntRingDeque(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
        this.data = new int[capacity];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    public void addFirst(int value) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }
        head = (head - 1 + capacity) % capacity;
        data[head] = value;
        size++;
    }

    public void addLast(int value) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }
        data[tail] = value;
        tail = (tail + 1) % capacity;
        size++;
    }

    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int value = data[head];
        head = (head + 1) % capacity;
        size--;
        return value;
    }

    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        tail = (tail - 1 + capacity) % capacity;
        int value = data[tail];
        size--;
        return value;
    }

    public int first() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return data[head];
    }

    public int last() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return data[(tail - 1 + capacity) % capacity];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}