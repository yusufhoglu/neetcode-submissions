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
        // copyNode
        // itertae over list and put the node to map/then copy it and put the copy as value
        // Nodeu values -> node
        if (head == null) return null;
        Node copyHead;
        HashMap<Node, Node> nodeMap = new HashMap<>();

        copyHead = copyOf(head, nodeMap);
        return copyHead;
        // Node curr = copyHead;
        // while(curr.next != null) {
        //     if(!nodeMap.containsKey(curr.next)) {
        //         curr.next = copyOf(curr.next, nodeMap);
        //     } else {
        //         curr.next = nodeMap.get(head);
        //     }
        //     curr = curr.next;
        // }

        // return copyHead;
    }

    private Node copyOf(Node node, HashMap<Node, Node> map) {
        if (node == null || map.containsKey(node)) {
            return node;
        }

        int val = node.val;
        Node next = node.next;
        Node random = node.random;

        Node copyNode = new Node(val);
        map.put(node, copyNode);
        
        copyNode.next = copyOf(next, map);
        copyNode.random = map.get(random);

        return copyNode;
    }
}
