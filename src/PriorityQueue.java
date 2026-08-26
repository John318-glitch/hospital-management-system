
public class PriorityQueue<t> extends LinkedListQ<t> {
    int size;

    public PriorityQueue() {
        super();
        size = 0;
    }

    public void enqueue(t x, int y) {
        addLast(x, y);
        size++;
    }

    public t dequeue() {
        if (size <= 0 || first == null) return null;
        t removed = removefirst();
        size--;
        return removed;
    }

    public t peek() {
        if (first == null) return null;
        return first.data;
    }

    public void display() {
        super.display();
    }

    public int size() {
        return size;
    }
}
