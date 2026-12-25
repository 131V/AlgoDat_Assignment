package Stack;

public class InfixToPostfix {
    public static int symbols(char op) {
        if (op == '+' || op == '-') {
            return 1;
        } else if (op == '*' || op == '/' || op == '%') {
            return 2;
        } else if (op == '^') {
            return 3;
        }
        return 0;
    }

    private static boolean isRightAssociative(char op) {
        return op == '^';
    }

    public static String convert(String infix) {
        String postfix = "";
        Stack stack = new LinkedStack();

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (c == ' ') {
                continue;
            }

            if (Character.isLetterOrDigit(c)) {
                postfix += c;
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && (char) stack.peek() != '(') {
                    postfix += stack.pop();
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Kurung tidak seimbang: " + infix);
                }
                stack.pop(); // buang '('
            } else {
                while (!stack.isEmpty()
                        && (char) stack.peek() != '('
                        && (symbols((char) stack.peek()) > symbols(c)
                        || (symbols((char) stack.peek()) == symbols(c) && !isRightAssociative(c)))) {
                    postfix += stack.pop();
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            char op = (char) stack.pop();
            if (op == '(') {
                throw new IllegalArgumentException("Kurung tidak seimbang: " + infix);
            }
            postfix += op;
        }

        return postfix;
    }
}
