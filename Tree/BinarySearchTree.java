package Tree;

import Queue.LinkedQueue;
import Queue.Queue;
import Stack.LinkedStack;
import Stack.Stack;

public class BinarySearchTree {
    private static class StateEntry {
        final TreeNode node;
        final int state;

        StateEntry(TreeNode node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    private TreeNode root = null;

    public BinarySearchTree() {
    }

    public BinarySearchTree(TreeNode root) {
        this.root = root;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public TreeNode getRoot() {
        return root;
    }

    // ==================== Operasi Dasar BST ====================

    public void insert(int value) {
        root = insertHelper(root, null, value, false);
    }

    public void insertAllowDuplicate(int value) {
        root = insertHelper(root, null, value, true);
    }

    private TreeNode insertHelper(TreeNode node, TreeNode parent, int value, boolean allowDuplicate) {
        if (node == null) {
            return new TreeNode(value, null, null, parent);
        }

        if (value < node.data) {
            node.left = insertHelper(node.left, node, value, allowDuplicate);
        } else if (value > node.data || allowDuplicate) {
            node.right = insertHelper(node.right, node, value, allowDuplicate);
        }
        return node;
    }

    public boolean search(int value) {
        return findNode(value) != null;
    }

    public TreeNode findNode(int value) {
        TreeNode current = root;
        while (current != null) {
            if (value == current.data) {
                return current;
            }
            current = (value < current.data) ? current.left : current.right;
        }
        return null;
    }

    public Integer findMin() {
        if (root == null) {
            return null;
        }
        return findMinNode(root).data;
    }

    public Integer findMax() {
        if (root == null) {
            return null;
        }
        TreeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    private TreeNode findMinNode(TreeNode node) {
        TreeNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public void delete(int value) {
        root = deleteHelper(root, value);
        if (root != null) {
            root.parent = null;
        }
    }

    private TreeNode deleteHelper(TreeNode node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.data) {
            node.left = deleteHelper(node.left, value);
            if (node.left != null) {
                node.left.parent = node;
            }
        } else if (value > node.data) {
            node.right = deleteHelper(node.right, value);
            if (node.right != null) {
                node.right.parent = node;
            }
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            TreeNode successor = findMinNode(node.right);
            node.data = successor.data;
            node.right = deleteHelper(node.right, successor.data);
            if (node.right != null) {
                node.right.parent = node;
            }
        }
        return node;
    }

    // ==================== Properti Tree ====================

    public int size() {
        return sizeHelper(root);
    }

    private int sizeHelper(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + sizeHelper(node.left) + sizeHelper(node.right);
    }

    /** Tinggi berdasarkan jumlah node pada jalur terpanjang (kosong = 0, satu node = 1). */
    public int height() {
        return heightHelper(root);
    }

    private int heightHelper(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftH = heightHelper(node.left);
        int rightH = heightHelper(node.right);
        return 1 + (leftH > rightH ? leftH : rightH);
    }

    /** Tinggi berdasarkan jumlah edge pada jalur terpanjang (kosong = -1, satu node = 0). */
    public int heightByEdges() {
        return height() - 1;
    }

    /** Kedalaman node dari root (dalam jumlah edge). Mengembalikan -1 jika tidak ditemukan. */
    public int depth(int value) {
        TreeNode current = root;
        int d = 0;
        while (current != null) {
            if (value == current.data) {
                return d;
            }
            current = (value < current.data) ? current.left : current.right;
            d++;
        }
        return -1;
    }

    public int countLeaves() {
        return countLeavesHelper(root);
    }

    private int countLeavesHelper(TreeNode node) {
        if (node == null) {
            return 0;
        }
        if (node.isLeaf()) {
            return 1;
        }
        return countLeavesHelper(node.left) + countLeavesHelper(node.right);
    }

    public int countInternalNodes() {
        return size() - countLeaves();
    }

    /** Strictly Binary Tree: setiap node memiliki 0 atau 2 child. */
    public boolean isStrictlyBinary() {
        return isStrictlyBinaryHelper(root);
    }

    private boolean isStrictlyBinaryHelper(TreeNode node) {
        if (node == null || node.isLeaf()) {
            return true;
        }
        if (node.left != null && node.right != null) {
            return isStrictlyBinaryHelper(node.left) && isStrictlyBinaryHelper(node.right);
        }
        return false;
    }

    /** Perfect / Complete (definisi slide PDF 1 hal. 13): semua level penuh dengan tinggi sama. */
    public boolean isPerfect() {
        return isPerfectHelper(root);
    }

    private boolean isPerfectHelper(TreeNode node) {
        if (node == null) {
            return false;
        }
        if (node.isLeaf()) {
            return true;
        }
        return isPerfectHelper(node.left)
                && isPerfectHelper(node.right)
                && heightHelper(node.left) == heightHelper(node.right);
    }

    /** Complete Binary Tree (definisi CS201 hal. 29): level terisi dari kiri ke kanan menggunakan LinkedQueue. */
    public boolean isComplete() {
        if (root == null) {
            return true;
        }

        Queue queue = new LinkedQueue();
        queue.enqueue(root);
        boolean seenNull = false;

        while (!queue.isEmpty()) {
            TreeNode current = (TreeNode) queue.dequeue();
            if (current == null) {
                seenNull = true;
            } else {
                if (seenNull) {
                    return false;
                }
                queue.enqueue(current.left);
                queue.enqueue(current.right);
            }
        }
        return true;
    }

    // ==================== Traversal Rekursif ====================

    public int[] preOrderRecursive() {
        int[] result = new int[size()];
        preOrderRecHelper(root, result, new int[]{0});
        return result;
    }

    private void preOrderRecHelper(TreeNode node, int[] result, int[] idx) {
        if (node == null) {
            return;
        }
        result[idx[0]++] = node.data;
        preOrderRecHelper(node.left, result, idx);
        preOrderRecHelper(node.right, result, idx);
    }

    public int[] inOrderRecursive() {
        int[] result = new int[size()];
        inOrderRecHelper(root, result, new int[]{0});
        return result;
    }

    private void inOrderRecHelper(TreeNode node, int[] result, int[] idx) {
        if (node == null) {
            return;
        }
        inOrderRecHelper(node.left, result, idx);
        result[idx[0]++] = node.data;
        inOrderRecHelper(node.right, result, idx);
    }

    public int[] postOrderRecursive() {
        int[] result = new int[size()];
        postOrderRecHelper(root, result, new int[]{0});
        return result;
    }

    private void postOrderRecHelper(TreeNode node, int[] result, int[] idx) {
        if (node == null) {
            return;
        }
        postOrderRecHelper(node.left, result, idx);
        postOrderRecHelper(node.right, result, idx);
        result[idx[0]++] = node.data;
    }

    // ==================== Traversal Iteratif (menggunakan Stack.LinkedStack) ====================

    public int[] preOrderIterative() {
        int[] result = new int[size()];
        if (root == null) {
            return result;
        }

        Stack stack = new LinkedStack();
        stack.push(root);
        int idx = 0;

        while (!stack.isEmpty()) {
            TreeNode current = (TreeNode) stack.pop();
            result[idx++] = current.data;

            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }
        return result;
    }

    public int[] inOrderIterative() {
        int[] result = new int[size()];
        if (root == null) {
            return result;
        }

        Stack stack = new LinkedStack();
        TreeNode current = root;
        int idx = 0;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = (TreeNode) stack.pop();
            result[idx++] = current.data;
            current = current.right;
        }
        return result;
    }

    public int[] postOrderIterative() {
        int[] result = new int[size()];
        if (root == null) {
            return result;
        }

        Stack stack = new LinkedStack();
        stack.push(new StateEntry(root, 1));
        int idx = 0;

        while (!stack.isEmpty()) {
            StateEntry entry = (StateEntry) stack.pop();
            if (entry.state == 1) {
                stack.push(new StateEntry(entry.node, 2));
                if (entry.node.right != null) {
                    stack.push(new StateEntry(entry.node.right, 1));
                }
                if (entry.node.left != null) {
                    stack.push(new StateEntry(entry.node.left, 1));
                }
            } else {
                result[idx++] = entry.node.data;
            }
        }
        return result;
    }

    // ==================== In-order Menggunakan Parent Field ====================

    public int[] inOrderWithParent() {
        int[] result = new int[size()];
        if (root == null) {
            return result;
        }

        TreeNode q = null;
        TreeNode p = root;
        int idx = 0;

        do {
            while (p != null) {
                q = p;
                p = p.left;
            }
            if (q != null) {
                result[idx++] = q.data;
                p = q.right;
            }
            while (q != null && p == null) {
                do {
                    p = q;
                    q = p.parent;
                } while (!p.isLeftChild() && q != null);

                if (q != null) {
                    result[idx++] = q.data;
                    p = q.right;
                }
            }
        } while (q != null);

        return result;
    }

    // ==================== Level-order Traversal (menggunakan Queue.LinkedQueue) ====================

    public int[] levelOrder() {
        int[] result = new int[size()];
        if (root == null) {
            return result;
        }

        Queue queue = new LinkedQueue();
        queue.enqueue(root);
        int idx = 0;

        while (!queue.isEmpty()) {
            TreeNode current = (TreeNode) queue.dequeue();
            result[idx++] = current.data;

            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return result;
    }

    // ==================== Binary Tree Sort ====================

    public static int[] binaryTreeSort(int[] input) {
        if (input == null || input.length == 0) {
            return new int[0];
        }
        BinarySearchTree bst = new BinarySearchTree();
        for (int i = 0; i < input.length; i++) {
            bst.insertAllowDuplicate(input[i]);
        }
        return bst.inOrderRecursive();
    }

    // ==================== Tampilan Tree (ASCII) ====================

    public void printTree() {
        if (root == null) {
            System.out.println("(tree kosong)");
            return;
        }
        printTreeHelper(root, "", true);
    }

    private void printTreeHelper(TreeNode node, String prefix, boolean isTail) {
        if (node == null) {
            return;
        }
        System.out.println(prefix + (isTail ? "\\-- " : "+-- ") + node.data);
        String childPrefix = prefix + (isTail ? "    " : "|   ");

        if (node.left != null && node.right != null) {
            printTreeHelper(node.right, childPrefix + "R:", false);
            printTreeHelper(node.left, childPrefix + "L:", true);
        } else if (node.right != null) {
            printTreeHelper(node.right, childPrefix + "R:", true);
        } else if (node.left != null) {
            printTreeHelper(node.left, childPrefix + "L:", true);
        }
    }

    public static String arrayToString(int[] values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            sb.append(values[i]);
            if (i < values.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}
