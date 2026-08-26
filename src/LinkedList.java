
public class LinkedList<t> {
	protected Node<t> first;
	protected Node<t> rear;
	protected int size;

	public LinkedList() {
		first = null;
		rear = null;
		size = 0;
	}

	public boolean isEmpty() {
		return first == null;
	}

	public void add(t data) {
		Node<t> N = new Node<t>(data);
		if (isEmpty()) {
			first = rear = N;
		} else {
			N.next = first;
			first = N;
		}
		size++;
	}

	public void add_back(t data) {
		Node<t> N = new Node<t>(data);
		if (isEmpty()) {
			first = rear = N;
		} else {
			rear.next = N;
			rear = N;
		}
		size++;
	}

	// remove and return head
	public t remove() {
		if (isEmpty()) {
			return null;
		} else {
			Node<t> p = first;
			first = first.next;
			if (first == null) { // list became empty
				rear = null;
			}
			t x = p.data;
			p.next = null;
			size--;
			return x;
		}
	}

	// remove a specific element
	public t remove(t element) {
		if (isEmpty()) {
			return null;
		}

		Node<t> current = first;
		Node<t> prev = null;

		while (current != null) {
			if ((current.data == null && element == null) || (current.data != null && current.data.equals(element))) {
				// remove current
				if (prev == null) { // removing first
					first = current.next;
					if (first == null) {
						rear = null;
					}
				} else {
					prev.next = current.next;
					if (prev.next == null) {
						rear = prev;
					}
				}
				t removed = current.data;
				current.next = null;
				size--;
				return removed;
			}
			prev = current;
			current = current.next;
		}
		return null; // not found
	}

	public void display() {
		Node<t> current = first;
		while (current != null) {
			System.out.print(current.data + " then ");
			current = current.next;
		}
	}

	public void delete() {
		first = null;
		rear = null;
		size = 0;
	}

	public t get(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Invalid index: " + index);
		}

		Node<t> current = first;
		int i = 0;
		while (i < index) {
			current = current.next;
			i++;
		}

		return current.data;
	}

	public int getsize() {
		return size;
	}
}
