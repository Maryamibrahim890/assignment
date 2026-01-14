class ArrayQueue {
    private int[] queue;
    private int front, rear, size, capacity;

    public ArrayQueue(int initialCapacity) {
        this.capacity = initialCapacity;
        this.queue = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    private void resize() {
        int newCapacity = capacity * 2;
        int[] newArray = new int[newCapacity];
        System.out.println("⚠️ Resizing: Capacity " + capacity + " -> " + newCapacity);

        // Copy elements in correct order (starting from front)
        for (int i = 0; i < size; i++) {
            newArray[i] = queue[(front + i) % capacity];
        }

        queue = newArray;
        front = 0;
        rear = size - 1;
        capacity = newCapacity;
    }

    public void enqueue(int val) {
        if (size == capacity) resize();
        rear = (rear + 1) % capacity;
        queue[rear] = val;
        size++;
    }

    public int dequeue() {
        if (size == 0) throw new IllegalStateException("Queue empty");
        int val = queue[front];
        front = (front + 1) % capacity;
        size--;
        return val;
    }

    public int peek() {
        if (size == 0) throw new IllegalStateException("Queue empty");
        return queue[front];
    }

    public void display() {
        System.out.print("Queue: ");
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % capacity] + " ");
        }
        System.out.println();
    }

    public void findMinMax() {
        if (size == 0) return;
        int min = queue[front], max = queue[front];
        for (int i = 0; i < size; i++) {
            int val = queue[(front + i) % capacity];
            if (val < min) min = val;
            if (val > max) max = val;
        }
        System.out.println("Min: " + min + " | Max: " + max);
    }
}