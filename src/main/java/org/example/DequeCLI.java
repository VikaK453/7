package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DequeCLI {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringRingDeque deque = new StringRingDeque(500);

        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase();

            try {
                switch (command) {
                    case "EXIT":
                        return;
                    case "ADD_FIRST":
                        checkArgs(parts, 2);
                        deque.addFirst(parts[1]);
                        break;
                    case "ADD_LAST":
                        checkArgs(parts, 2);
                        deque.addLast(parts[1]);
                        break;
                    case "REMOVE_FIRST":
                        checkArgs(parts, 1);
                        System.out.println(deque.removeFirst());
                        break;
                    case "REMOVE_LAST":
                        checkArgs(parts, 1);
                        System.out.println(deque.removeLast());
                        break;
                    case "FIRST":
                        checkArgs(parts, 1);
                        System.out.println(deque.first());
                        break;
                    case "LAST":
                        checkArgs(parts, 1);
                        System.out.println(deque.last());
                        break;
                    case "SIZE":
                        checkArgs(parts, 1);
                        System.out.println(deque.size());
                        break;
                    case "EMPTY":
                        checkArgs(parts, 1);
                        System.out.println(deque.isEmpty() ? "YES" : "NO");
                        break;
                    default:
                        System.out.println("ERROR");
                }
            } catch (IllegalStateException | IllegalArgumentException e) {
                System.out.println("ERROR");
            }
        }
    }

    private static void checkArgs(String[] parts, int expectedCount) {
        if (parts.length != expectedCount) {
            throw new IllegalArgumentException("Wrong number of arguments");
        }
    }
}