package edu.princeton.cs.algs4.week3;

import java.util.Scanner;
import java.util.Stack;

public class BalancedBrackets {
    private  static char classification (char c){
        switch (c){
            case ']':
                return '[';
            case '}':
                return '{';
            case ')':
                return '(';
            default:
                return ' ';
        }
    }

    private static String isBalanced (String input){
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < input.length(); i ++){
            char c = input.charAt(i);
            char classi = classification(c);
            if (classi == ' '){
                stack.push(c);
            }else {
                if (stack.isEmpty()){
                    return "NO";
                }
                if (stack.pop() != classi){
                    return "NO";
                }
            }
        }
        if (stack.isEmpty()){
            return "YES";
        }
        return "NO";
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        String input = scanner.nextLine();

        System.out.println(isBalanced(input));
    }
}
