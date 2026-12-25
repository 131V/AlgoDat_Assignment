package examples.tree;

import Tree.BinarySearchTree;
import Tree.ExpressionTree;

public class TreeMain {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("1. BST / Binary Tree Sort (25,57,48,37,12,92,86,33)");
        System.out.println("==============================================");
        int[] data = {25, 57, 48, 37, 12, 92, 86, 33};
        BinarySearchTree bst = new BinarySearchTree();
        for (int i = 0; i < data.length; i++) {
            bst.insert(data[i]);
        }

        bst.printTree();
        System.out.println();
        System.out.println("Size             : " + bst.size());
        System.out.println("Height (node)    : " + bst.height());
        System.out.println("Height (edge)    : " + bst.heightByEdges());
        System.out.println("Depth node 33    : " + bst.depth(33));
        System.out.println("Leaves / Internal: " + bst.countLeaves() + " / " + bst.countInternalNodes());
        System.out.println("Min / Max        : " + bst.findMin() + " / " + bst.findMax());
        System.out.println("Strictly Binary  : " + bst.isStrictlyBinary());
        System.out.println("Complete (CS201) : " + bst.isComplete());
        System.out.println("Perfect (PDF 1)  : " + bst.isPerfect());
        System.out.println();

        System.out.println("Pre-order  (rekursif) : " + BinarySearchTree.arrayToString(bst.preOrderRecursive()));
        System.out.println("Pre-order  (stack)    : " + BinarySearchTree.arrayToString(bst.preOrderIterative()));
        System.out.println("In-order   (rekursif) : " + BinarySearchTree.arrayToString(bst.inOrderRecursive()));
        System.out.println("In-order   (stack)    : " + BinarySearchTree.arrayToString(bst.inOrderIterative()));
        System.out.println("In-order   (parent)   : " + BinarySearchTree.arrayToString(bst.inOrderWithParent()));
        System.out.println("Post-order (rekursif) : " + BinarySearchTree.arrayToString(bst.postOrderRecursive()));
        System.out.println("Post-order (stack)    : " + BinarySearchTree.arrayToString(bst.postOrderIterative()));
        System.out.println("Level-order (queue)   : " + BinarySearchTree.arrayToString(bst.levelOrder()));
        System.out.println();

        System.out.println("search(48)       : " + bst.search(48));
        System.out.println("search(99)       : " + bst.search(99));
        System.out.println("Binary Tree Sort : " + BinarySearchTree.arrayToString(BinarySearchTree.binaryTreeSort(data)));
        bst.delete(57);
        System.out.println("After delete(57) : " + BinarySearchTree.arrayToString(bst.inOrderRecursive()));

        System.out.println("\n==============================================");
        System.out.println("2. Complete & Perfect Binary Tree");
        System.out.println("==============================================");
        int[] perfectData = {4, 2, 6, 1, 3, 5, 7};
        BinarySearchTree perfectTree = new BinarySearchTree();
        for (int i = 0; i < perfectData.length; i++) {
            perfectTree.insert(perfectData[i]);
        }
        perfectTree.printTree();
        System.out.println("Strictly Binary  : " + perfectTree.isStrictlyBinary());
        System.out.println("Complete (CS201) : " + perfectTree.isComplete());
        System.out.println("Perfect (PDF 1)  : " + perfectTree.isPerfect());
        System.out.println("Level-order      : " + BinarySearchTree.arrayToString(perfectTree.levelOrder()));

        System.out.println("\n==============================================");
        System.out.println("3. Expression Tree (2 * 3 + 8 / 4)");
        System.out.println("==============================================");
        ExpressionTree expr = new ExpressionTree(
                ExpressionTree.branch("+",
                        ExpressionTree.branch("*", ExpressionTree.leaf("2"), ExpressionTree.leaf("3")),
                        ExpressionTree.branch("/", ExpressionTree.leaf("8"), ExpressionTree.leaf("4"))
                )
        );
        System.out.println("Prefix  (Pre-order)  : " + expr.toPrefix());
        System.out.println("Infix   (In-order)   : " + expr.toInfix());
        System.out.println("Postfix (Post-order) : " + expr.toPostfix());
        System.out.println("Level-order          : " + expr.toLevelOrder());
        System.out.println("Hasil evaluasi       : " + expr.evaluate());
    }
}
