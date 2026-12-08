class Node {
    int val;
    Node next;
    Node prev;

    public Node(int val) {
        this.val = val;
    }
}

class Deque {
    Node head;
    Node tail;
    int size;
    public Deque() {
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.prev = head;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void append(int value) {
        Node curr = new Node(value);
        curr.prev = tail.prev;
        curr.next = tail;
        tail.prev.next = curr;
        tail.prev = curr;
        size++;
    }

    public void appendleft(int value) {
        Node curr = new Node(value);
        curr.next = head.next;
        curr.prev = head;
        head.next.prev = curr;
        head.next = curr;
        size++;
    }

    public int pop() {
        if (isEmpty()) return -1;
        Node target = tail.prev;
        int val = target.val;
        target.prev.next = tail;
        tail.prev = target.prev;
        size--;
        return val;
    }

    public int popleft() {
        if (isEmpty()) return -1;
        Node target = head.next;
        int val = target.val;
        head.next = target.next;
        target.next.prev = head;
        size--;
        return val;
    }
}
