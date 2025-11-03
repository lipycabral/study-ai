package vector;

import graph.Vertex;

public class GreedyOrderedVector {

    private final Vertex[] data;
    private int lastPosition;
    private final int capacity;

    public GreedyOrderedVector(int capacity) {
        this.data = new Vertex[capacity];
        this.lastPosition = -1;
        this.capacity = capacity;
    }

    public Vertex[] getData() {
        return data;
    }

    public void print() {
        if (lastPosition == -1) {
            System.out.println("The vector is empty");
        } else {
            for (int i = 0; i <= lastPosition; i++) {
                System.out.println(i + " - " + data[i].getName() + " - " + data[i].getDistanceToSource());
            }
        }
    }

    public void insert(Vertex value) {
        if (lastPosition == capacity - 1) {
            System.out.println("The vector is full");
        }

        int position = 0;
        for (int i = 0; i <= lastPosition; i++) {
            position = i;
            if (data[i].compareTo(value) > 0) {
                break;
            }
            if (i == lastPosition) {
                position = i + 1;
            }
        }

        int x = lastPosition;

        while (x >= position) {
            this.data[x + 1] = this.data[x];
            x--;
        }

        this.data[position] = value;
        lastPosition++;
    }

    public void remove(Vertex value) {
        if (lastPosition == -1) {
            System.out.println("The vector is empty");
        }

        int position = search(value);

        if (position == -1) {
            System.out.println("Value not found");
        } else {
            for (int i = position; i < lastPosition; i++) {
                this.data[i] = this.data[i + 1];
            }
            lastPosition--;
        }
    }

    public int search(Vertex value) {
        for (int i = 0; i <= lastPosition; i++) {
            if (this.data[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }
}
