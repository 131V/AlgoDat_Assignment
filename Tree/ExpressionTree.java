package Tree;

import Queue.LinkedQueue;
import Queue.Queue;

public class ExpressionTree {
    public static class ExprNode {
        String token;
        ExprNode left;
        ExprNode right;

        ExprNode(String token, ExprNode left, ExprNode right) {
            this.token = token;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }
    }

    private final ExprNode root;

    public ExpressionTree(ExprNode root) {
        this.root = root;
    }

    public static ExprNode leaf(String operand) {
        return new ExprNode(operand, null, null);
    }

    public static ExprNode branch(String operator, ExprNode left, ExprNode right) {
        return new ExprNode(operator, left, right);
    }

    public String toPrefix() {
        StringBuilder sb = new StringBuilder();
        prefixHelper(root, sb);
        return sb.toString().trim();
    }

    private void prefixHelper(ExprNode node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        sb.append(node.token).append(" ");
        prefixHelper(node.left, sb);
        prefixHelper(node.right, sb);
    }

    public String toInfix() {
        StringBuilder sb = new StringBuilder();
        infixHelper(root, sb);
        return sb.toString().trim();
    }

    private void infixHelper(ExprNode node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        infixHelper(node.left, sb);
        sb.append(node.token).append(" ");
        infixHelper(node.right, sb);
    }

    public String toPostfix() {
        StringBuilder sb = new StringBuilder();
        postfixHelper(root, sb);
        return sb.toString().trim();
    }

    private void postfixHelper(ExprNode node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        postfixHelper(node.left, sb);
        postfixHelper(node.right, sb);
        sb.append(node.token).append(" ");
    }

    public String toLevelOrder() {
        if (root == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Queue queue = new LinkedQueue();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            ExprNode current = (ExprNode) queue.dequeue();
            sb.append(current.token).append(" ");
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return sb.toString().trim();
    }

    public double evaluate() {
        return evalHelper(root);
    }

    private double evalHelper(ExprNode node) {
        if (node == null) {
            return 0;
        }
        if (node.isLeaf()) {
            return Double.parseDouble(node.token);
        }
        double leftVal = evalHelper(node.left);
        double rightVal = evalHelper(node.right);

        switch (node.token) {
            case "+":
                return leftVal + rightVal;
            case "-":
                return leftVal - rightVal;
            case "*":
                return leftVal * rightVal;
            case "/":
                if (rightVal == 0) {
                    throw new ArithmeticException("Pembagian dengan nol!");
                }
                return leftVal / rightVal;
            default:
                throw new IllegalArgumentException("Operator tidak dikenal: " + node.token);
        }
    }
}
