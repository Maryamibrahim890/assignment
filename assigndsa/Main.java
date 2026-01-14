



public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        // Operations 1 & 2
        list.insertAtBeginning(10);
        list.insertAtBeginning(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(5);
        list.insertAtEnd(50);

        // Operation 3
        list.displayForward();

        // Operations 4 - 7
        list.deleteFirst();
        list.deleteLast();
        list.deleteValue(20);
        list.deleteBeforeValue(30);
        list.deleteAfterValue(30);

        System.out.println("\n--- After Deletions ---");
        list.displayForward();
        list.displayBackward();

        // Operation 8
        list.displayMinMax();
    }
}