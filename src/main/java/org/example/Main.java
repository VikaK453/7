package org.example;

public class Main {
    public static void main(String[] args) {

        IntRingDeque deque = new IntRingDeque(3);

        deque.addLast(10);
        deque.addLast(20);
        deque.addFirst(5);

        System.out.println("Первый элемент: " + deque.first());
        System.out.println("Последний элемент: " + deque.last());
        System.out.println("Текущий размер: " + deque.size());

        System.out.println("\nПробуем добавить 4-й элемент в полный дек");
        try {
            deque.addLast(99);
        } catch (IllegalStateException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }

        System.out.println("\nУдаляем элементы:");
        System.out.println("Удален первый: " + deque.removeFirst());
        System.out.println("Удален последний: " + deque.removeLast());
        System.out.println("Удален первый: " + deque.removeFirst());

        System.out.println("\nПробуем удалить из пустого дека");
        try {
            deque.removeFirst();
        } catch (IllegalStateException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }

    }
}