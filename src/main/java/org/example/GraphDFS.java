package org.example;

import java.io.*;
import java.util.*;

public class GraphDFS {

    static class IntStack {
        private int[] data;
        private int top;
        private int capacity;

        public IntStack(int capacity) {
            this.capacity = capacity;
            this.data = new int[capacity];
            this.top = -1;
        }

        public void push(int value) { // Метод добавления элемента
            if (top == capacity - 1) {
                resize();
            }
            data[++top] = value;
        }

        public int pop() { // Метод извлечения элемента
            if (isEmpty()) throw new IllegalStateException("Stack is empty");
            return data[top--];
        }

        public boolean isEmpty() {
            return top == -1;
        }

        private void resize() { //Метод для увеличения массива вдвое
            int[] newData = new int[capacity * 2];
            System.arraycopy(data, 0, newData, 0, capacity);
            data = newData;
            capacity *= 2;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(reader.readLine());

        if (!st.hasMoreTokens()) return;

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());

        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(reader.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adj.get(u).add(v);
            adj.get(v).add(u);
        }


        for (int i = 0; i < n; i++) { //Сортировка соседей каждой вершины
            Collections.sort(adj.get(i));
        }

        boolean[] visited = new boolean[n]; // Массив для отслеживания посещённых вершин
        IntStack stack = new IntStack(n + 1);
        List<Integer> visitOrder = new ArrayList<>();

        stack.push(s);

        while (!stack.isEmpty()) {
            int v = stack.pop();

            if (!visited[v]) {
                visited[v] = true;
                visitOrder.add(v);

                List<Integer> neighbors = adj.get(v);// Список соседей вершины v

                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int neighbor = neighbors.get(i);
                    if (!visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }

        for (int i = 0; i < visitOrder.size(); i++) {
            System.out.print(visitOrder.get(i));
            if (i < visitOrder.size() - 1) System.out.print(" ");
        }
        System.out.println();
    }
}