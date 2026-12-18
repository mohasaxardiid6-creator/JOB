package JOB;

import java.awt.PrintJob;
public class Main {

    public static void main(String[] args) {

        CircularArrayQueue q =
                new CircularArrayQueue();

        // STEP 1
        System.out.println("STEP 1");

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        q.dequeue();

        // STEP 2
        System.out.println("\nSTEP 2");

        q.enqueue("Warsame", "File1.docx", 5);
        q.enqueue("Ahmed", "File2.pdf", 3);
        q.enqueue("Ali", "File3.docx", 4);
        q.enqueue("Hassan", "File4.pdf", 6);

        System.out.println("Size: " + q.size());
        System.out.println("Full: " + q.isFull());

        // STEP 3
        System.out.println("\nSTEP 3");

        q.dequeue();
        q.dequeue();

        System.out.println("Size: " + q.size());

        // STEP 4
        System.out.println("\nSTEP 4");

        q.enqueue("Omar", "File5.docx", 2);
        q.enqueue("Abdi", "File6.pdf", 7);

        // STEP 5
        System.out.println("\nSTEP 5");

        q.enqueue("Maryan", "File7.docx", 5);

        System.out.println("Size: " + q.size());

        // STEP 6
        System.out.println("\nSTEP 6");

        q.displayAll();

        while (!q.isEmpty()) {
            q.dequeue();
        }

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        // STEP 7
        System.out.println("\nSTEP 7");

        q.expandCapacity();

        System.out.println("Size: " + q.size());
    }
}