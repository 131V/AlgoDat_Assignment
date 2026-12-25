package examples.stack;

import Stack.InfixToPostfix;
import Stack.LinkedStack;

public class StackMain {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("1. Stacking using SinglyLinkedList");
        System.out.println("==============================================");
        LinkedStack s = new LinkedStack();
        s.push("A");
        s.push("B");
        s.push("C");
        s.printStack();

        System.out.println("Peek: " + s.peek());
        System.out.println("Pop : " + s.pop());
        s.printStack();

        System.out.println("\n==============================================");
        System.out.println("2. Infix to Postfix");
        System.out.println("==============================================");
        String[] formula = {
            "A + B * C",
            "(A + B) * C",
            "A + B * C - D / E",
            "2 + 3 * 4",
            "2 ^ 3 ^ 2",
            "(A + B) % C"
        };

        for (int i = 0; i < formula.length; i++) {
            String infix = formula[i];
            String postfix = InfixToPostfix.convert(infix);
            System.out.println("Infix  : " + infix);
            System.out.println("Postfix: " + postfix);
            System.out.println();
        }
    }
}
