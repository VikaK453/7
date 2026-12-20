package org.example;

public class StringRingDeque {
    private final String[] data;
    private final int capacity;
    private int head;
    private int tail;
    private int size;

    public StringRingDeque(int capacity) {
        this.capacity = capacity;
        this.data = new String[capacity];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    public void addFirst(String value) {
        if (isFull()) throw new IllegalStateException("Full");
        head = (head - 1 + capacity) % capacity;
        data[head] = value;
        size++;
    }

    public void addLast(String value) {
        if (isFull()) throw new IllegalStateException("Full");
        data[tail] = value;
        tail = (tail + 1) % capacity;
        size++;
    }

    public String removeFirst() {
        if (isEmpty()) throw new IllegalStateException("Empty");
        String value = data[head];
        data[head] = null;
        head = (head + 1) % capacity;
        size--;
        return value;
    }

    public String removeLast() {
        if (isEmpty()) throw new IllegalStateException("Empty");
        tail = (tail - 1 + capacity) % capacity;
        String value = data[tail];
        data[tail] = null;
        size--;
        return value;
    }

    public String first() {
        if (isEmpty()) throw new IllegalStateException("Empty");
        return data[head];
    }

    public String last() {
        if (isEmpty()) throw new IllegalStateException("Empty");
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