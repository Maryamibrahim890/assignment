class DoublyLinkedList {
    Node head, tail;

    // 1. Insert at Beginning
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // 2. Insert at End
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    // 3. Display Forward and Backward
    public void displayForward() {
        Node temp = head;
        System.out.print("Forward Traversal:  ");
        while (temp != null) {
            System.out.print(temp.data + (temp.next != null ? " <-> " : ""));
            temp = temp.next;
        }
        System.out.println();
    }

    public void displayBackward() {
        Node temp = tail;
        System.out.print("Backward Traversal: ");
        while (temp != null) {
            System.out.print(temp.data + (temp.prev != null ? " <-> " : ""));
            temp = temp.prev;
        }
        System.out.println();
    }

    // 4. Delete First and Last
    public void deleteFirst() {
        if (head == null) return;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    public void deleteLast() {
        if (tail == null) return;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    // 5. Delete by Value
    public void deleteValue(int value) {
        Node curr = head;
        while (curr != null) {
            if (curr.data == value) {
                if (curr == head) deleteFirst();
                else if (curr == tail) deleteLast();
                else {
                    curr.prev.next = curr.next;
                    curr.next.prev = curr.prev;
                }
                return;
            }
            curr = curr.next;
        }
    }

    // 6. Delete Before Value
    public void deleteBeforeValue(int value) {
        Node curr = head;
        while (curr != null) {
            if (curr.data == value && curr.prev != null) {
                Node nodeToDelete = curr.prev;
                if (nodeToDelete == head) {
                    deleteFirst();
                } else {
                    nodeToDelete.prev.next = curr;
                    curr.prev = nodeToDelete.prev;
                }
                return;
            }
            curr = curr.next;
        }
    }

    // 7. Delete After Value
    public void deleteAfterValue(int value) {
        Node curr = head;
        while (curr != null) {
            if (curr.data == value && curr.next != null) {
                Node nodeToDelete = curr.next;
                if (nodeToDelete == tail) {
                    deleteLast();
                } else {
                    nodeToDelete.next.prev = curr;
                    curr.next = nodeToDelete.next;
                }
                return;
            }
            curr = curr.next;
        }
    }

    // 8. Find Min and Max
    public void displayMinMax() {
        if (head == null) return;
        int min = head.data, max = head.data;
        Node curr = head;
        while (curr != null) {
            if (curr.data < min) min = curr.data;
            if (curr.data > max) max = curr.data;
            curr = curr.next;
        }
        System.out.println("Min Value: " + min + " | Max Value: " + max);
    }
}