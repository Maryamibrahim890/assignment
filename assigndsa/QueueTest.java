public class QueueTest {
    public static void main(String[] args) {

        // --- PART A: ARRAY QUEUE TEST ---
        System.out.println("=== Array-Based Queue (Initial Size: 3) ===");
        ArrayQueue arrayQueue = new ArrayQueue(3);

        System.out.println("Inserting 10, 20, 30...");
        arrayQueue.enqueue(10);
        arrayQueue.enqueue(20);
        arrayQueue.enqueue(30);
        arrayQueue.display();

        System.out.println("Inserting 40 (This should trigger resize)...");
        arrayQueue.enqueue(40); // Resize occurs here
        arrayQueue.display();

        System.out.println("Peek: " + arrayQueue.peek());
        System.out.println("Dequeued: " + arrayQueue.dequeue());
        arrayQueue.display();
        arrayQueue.findMinMax();

        System.out.println("\n" + "=".repeat(40) + "\n");

        // --- PART B: LINKED LIST QUEUE TEST ---
        System.out.println("=== Linked List-Based Queue ===");
        LinkedQueue llQueue = new LinkedQueue();

        System.out.println("Inserting 10, 20, 30, 40...");
        llQueue.enqueue(10);
        llQueue.enqueue(20);
        llQueue.enqueue(30);
        llQueue.enqueue(40);

        System.out.println("Peek: " + llQueue.peek());
        System.out.println("Dequeued: " + llQueue.dequeue());
        System.out.println("Dequeued: " + llQueue.dequeue());

        llQueue.findMinMax();
        // Since we can't 'display' as easily as an array without a loop,
        // the findMinMax confirms the remaining elements are 30 and 40.
    }
}