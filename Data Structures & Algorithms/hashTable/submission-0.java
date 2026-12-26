class Node {
    int key;
    int value;
    Node next;
    public Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class HashTable {
    int capacity;
    int size = 0;
    Node[] arr;

    public HashTable(int capacity) {
        if(capacity <= 1) throw new IllegalArgumentException("Capacity should be greater than 1");
        this.capacity = capacity;
        arr = new Node[capacity];
    }

    public void insert(int key, int value) {
        int cell = findCell(key);
        Node head = arr[cell];
        Node curr = head;
        while(curr != null) {
            if(curr.key == key) {
                curr.value = value;
                return;
            }
            curr = curr.next;
        }
        arr[cell] = new Node(key, value);
        arr[cell].next = head;

        if (++size >= capacity / 2) {
            resize();
        }
    }

    public int get(int key) {
        int cell = findCell(key);
        
        Node head = arr[cell];
        while (head != null) {
            if(head.key == key) return head.value;
            head = head.next;
        }
        return -1;
    }

    public boolean remove(int key) {
        int cell = findCell(key);
        Node head = arr[cell];
        Node prev = head;
        if(head != null && head.key == key) {
            arr[cell] = head.next;
            --size;
            return true;
        }

        while(head != null) {
            if(head.key == key) {
                prev.next = head.next;
                --size;
                return true;
            }
            prev = head;
            head = head.next;
        }
        return false;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public void resize() {
        Node[] tempArr = new Node[capacity*2];

        for(int i = 0; i < capacity; i++){
            Node curr = arr[i];
            while (curr != null) {
                Node tmp = curr.next;
                int cell = Math.floorMod(curr.key, capacity*2);
                Node head = tempArr[cell];
                tempArr[cell] = curr;
                tempArr[cell].next = head;
                curr = tmp;
            }
        }

        capacity *= 2;
        arr = tempArr;
    }

    private int findCell(int key){
        return Math.floorMod(key, capacity);
    }
}
