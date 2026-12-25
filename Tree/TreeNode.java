package Tree;

public class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
    TreeNode parent;

    public TreeNode(int data) {
        this(data, null, null, null);
    }

    public TreeNode(int data, TreeNode left, TreeNode right, TreeNode parent) {
        this.data = data;
        this.left = left;
        this.right = right;
        this.parent = parent;
    }

    public int getData() {
        return data;
    }

    public TreeNode getLeft() {
        return left;
    }

    public TreeNode getRight() {
        return right;
    }

    public TreeNode getParent() {
        return parent;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    public boolean isLeftChild() {
        return parent != null && parent.left == this;
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}
