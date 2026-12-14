class TreeNode {
    TreeNode left;
    TreeNode right;

    int key;
    int val;

    public TreeNode(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class TreeMap {
    private TreeNode head;

    public TreeMap() {
        head = null;
    }

    public void insert(int key, int val) {
        TreeNode newNode = new TreeNode(key, val);
        if (head == null) {
            head = newNode;
            return;
        }

        TreeNode curr = head;
        TreeNode parent = null;
        while (curr != null) {
            parent = curr;
            if (curr.key > key) {
                curr = curr.left;
            } else if (curr.key < key) {
                curr = curr.right;
            } else {
                curr.val = val;
                return;
            }
        }

        if (parent.key > key) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }
    }

    public int get(int key) {
        TreeNode curr = head;
        while (curr != null) {
            if (curr.key > key) {
                curr = curr.left;
            } else if (curr.key < key) {
                curr = curr.right;
            } else {
                return curr.val;
            }
        }
        return -1;
    }

    public int getMin() {
        if (head == null) {
            return -1;
        }
        TreeNode curr = head;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr.val;
    }

    public int getMax() {
        if (head == null) {
            return -1;
        }
        TreeNode curr = head;
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.val;
    }

    public void remove(int key) {
        TreeNode parent = null;
        TreeNode curr = head;
        while (curr != null && curr.key != key) {
            parent = curr;
            curr = (curr.key > key) ? curr.left : curr.right;
        }
        if (curr == null) {
            return;
        }

        TreeNode replacement;
        if (curr.left == null) {
            replacement = curr.right;
        } else if (curr.right == null) {
            replacement = curr.left;
        } else {
            replacement = findMinAndRemove(curr);
            replacement.left = curr.left;
            replacement.right = curr.right;
        }

        if (parent == null) {
            head = replacement;
        } else if (parent.left == curr) {
            parent.left = replacement;
        } else {
            parent.right = replacement;
        }
    }

    private TreeNode findMinAndRemove(TreeNode node) {
        TreeNode parent = node;
        TreeNode curr = node.right;
        while (curr.left != null) {
            parent = curr;
            curr = curr.left;
        }
        if (parent == node) {
            parent.right = curr.right;
        } else {
            parent.left = curr.right;
        }
        return curr;
    }

    public List<Integer> getInorderKeys() {
        List<Integer> arr = new ArrayList<>();
        traverse(head, arr);
        return arr;
    }

    private void traverse(TreeNode curr, List<Integer> arr) {
        if (curr == null) {
            return;
        }
        traverse(curr.left, arr);
        arr.add(curr.key);
        traverse(curr.right, arr);
    }
}