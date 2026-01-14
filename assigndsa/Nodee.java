class Nodee {
    int data;
    Node next;
    Nodee(int d) { data = d; next = null; }
}

class LinkedQueue {
    private Node front, rear;

    public void enqueue(int data) {
        Node newNode = new Node(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    public int dequeue() {
        if (front == null) throw new IllegalStateException("Queue empty");
        int val = front.data;
        front = front.next;
        if (front == null) rear = null;
        return val;
    }

    public int peek() {
        return (front != null) ? front.data : -1;
    }

    public void findMinMax() {
        if (front == null) return;
        int min = front.data, max = front.data;
        Node temp = front;
        while (temp != null) {
            if (temp.data < min) min = temp.data;
            if (temp.data > max) max = temp.data;
            temp = temp.next;
        }
        System.out.println("Min: " + min + " | Max: " + max);
    }
}