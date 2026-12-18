package JOB;

import java.awt.print.PrinterJob;

public class CircularArrayQueue{

    private PrintJob[] queue;
    private int front;
    private int size;
    private int capacity;
    private int nextID = 101;

    CircularArrayQueue() {
        capacity = 4;
        queue = new PrintJob[capacity];
        front = 0;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }

    public void expandCapacity() {

        int newCapacity = capacity * 2;
        PrintJob[] newQueue =
                new PrintJob[newCapacity];

        for (int i = 0; i < size; i++) {
            newQueue[i] =
                    queue[(front + i) % capacity];
        }

        queue = newQueue;
        capacity = newCapacity;
        front = 0;

        System.out.println("Capacity expanded to "
                + capacity);
    }

    public void enqueue(String studentName,
                        String documentName,
                        int pages) {

        if (studentName.trim().isEmpty()
                || documentName.trim().isEmpty()
                || pages <= 0) {

            System.out.println("Invalid input!");
            return;
        }

        if (isFull()) {
            expandCapacity();
        }

        String id = "J" + nextID;
        nextID++;

        PrintJob job = new PrintJob(
                id, studentName, documentName, pages);

        int rear = (front + size) % capacity;

        queue[rear] = job;
        size++;

        System.out.println("Job added: " + id);
    }

    public PrintJob dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        PrintJob removed = queue[front];

        queue[front] = null;

        front = (front + 1) % capacity;
        size--;

        System.out.println("Printed: " + removed);

        return removed;
    }

    public void displayAll() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("Waiting Print Jobs:");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            System.out.println(queue[index]);
        }
    }
}