
public class LinkedListQ<t> {
    protected NodePr<t> first;
    protected NodePr<t> rear;

    public LinkedListQ() {
        first = null;
        rear = null;
    }

    public boolean isEmpty() {
        return first == null;
    }

  
    public void addLast(t x, int y) {
        NodePr<t> newNode = new NodePr<t>(x, y);
        if (isEmpty()) {
            first = rear = newNode;
            return;
        }

    
        if (y >= first.priority) {
            newNode.next = first;
            first = newNode;
            return;
        }

      
        NodePr<t> current = first;
        while (current.next != null && current.next.priority > y) {
            current = current.next;
        }
      
        newNode.next = current.next;
        current.next = newNode;
        if (newNode.next == null) {
            rear = newNode;
        }
    }

    public t removefirst() {
        if (isEmpty()) {
            return null;
        } else {
            NodePr<t> p = first;
            first = first.next;
            if (first == null) {
                rear = null;
            }
            t x = p.data;
            p.next = null;
            return x;
        }
    }

    public void display() {
        NodePr<t> current = first;
        while (current != null) {
            System.out.print(current.data + " then ");
            current = current.next;
        }
    }
}
