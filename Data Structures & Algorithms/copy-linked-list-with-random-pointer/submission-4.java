/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        Node copyHead;
        HashMap<Node, Node> nodeMap = new HashMap<>();
        copyHead = copyOf(head, nodeMap);
        return copyHead;
    }

    private Node copyOf(Node node, HashMap<Node, Node> map) {
        if (node == null || map.containsKey(node)) {
            return map.get(node);
        }

        int val = node.val;
        Node next = node.next;
        Node random = node.random;

        Node copyNode = new Node(val);
        
        map.putIfAbsent(node, copyNode);

        copyNode.next = copyOf(next, map);
        copyNode.random = copyOf(random, map);

        return copyNode;
    }
}
