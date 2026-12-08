class Node {
    int val;
    Node next;
    
    public Node(int val) {
        this.val = val;
    }
}

class LinkedList {
    Node head;
    Node tail;
    int size;

    public LinkedList() {
        this.head = new Node(-1);
        this.tail = this.head;
        this.size = 0;
    }

    public int get(int index) {
        if (index < 0 || index >= size) return -1;
        Node curr = head.next;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        return curr.val;
    }

    public void insertHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head.next;
        head.next = newNode;
        if (newNode.next == null) {
            tail = newNode;
        }
        size++;
    }

    public void insertTail(int val) {
        Node newNode = new Node(val);
        tail.next = newNode;
        tail = newNode;
        size++;
    }

    public boolean remove(int index) {
        if (index < 0 || index >= size) {
            return false;
        }
        Node curr = head;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        if (curr.next == tail) {
            tail = curr;
        }
        curr.next = curr.next.next;
        size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        Node curr = head.next;
        ArrayList<Integer> arr = new ArrayList<>();
        while (curr != null) {
            arr.add(curr.val);
            curr = curr.next;
        }
        return arr;
    }
}