package edu.princeton.cs.algs4.week3;

import java.util.Scanner;
import java.util.Stack;

public class RPN {

    // Helper method to set operator precedence
    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter infix expression: ");
        String input = scanner.nextLine();

        StringBuilder output = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            // Skip spaces
            if (Character.isWhitespace(c)) {
                continue;
            }

            // 1. If character is a digit or decimal, build the full number
            //Immediately push to output and add space at the end
            if (Character.isDigit(c) || c == '.') {
                while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                    output.append(input.charAt(i));
                    i++;
                }
                output.append(' '); // Space separator after number
                i--; // Step back to compensate for loop over-increment
            }
            // 2. If '(', push onto stack
            else if (c == '(') {
                stack.push(c);
            }
            // 3. If ')', pop from stack to output until matching '(' is found
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop()).append(' ');
                }
                if (!stack.isEmpty() && stack.peek() == '(') {
                    stack.pop(); // Discard the '('
                } else {
                    System.out.println("Error: Mismatched parentheses!");
                    return;
                }
            }
            // 4. If operator (+, -, *, /)
            else {
                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek())) {
                    output.append(stack.pop()).append(' ');
                }
                stack.push(c);
            }
        }

        // Pop remaining operators left on the stack
        while (!stack.isEmpty()) {
            if (stack.peek() == '(' || stack.peek() == ')') {
                System.out.println("Error: Mismatched parentheses!");
                return;
            }
            output.append(stack.pop()).append(' ');
        }

        System.out.println("RPN (Postfix): " + output.toString().trim());
    }
}
