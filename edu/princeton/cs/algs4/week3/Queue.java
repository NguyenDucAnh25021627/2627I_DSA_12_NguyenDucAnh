package edu.princeton.cs.algs4.week3;

import java.util.Scanner;
import java.util.Stack;

public class Queue<T> {
    private final Stack<T> normalStack;
    private final Stack<T> reverseStack;


    public Queue () {
        this.normalStack = new Stack<>();
        this.reverseStack = new Stack<>();
    }
    public void checkEnqueue(){
        if (reverseStack.isEmpty()){
            while (!normalStack.isEmpty()){
                reverseStack.push(normalStack.pop());
            }
        }
    }
    public void enqueue (T element){
        normalStack.push(element);
    }
    public T dequeue (){
        checkEnqueue();
        return reverseStack.pop();
    }
    public void printTop (){
        checkEnqueue();
        System.out.println(reverseStack.peek());
    }
}

class Solution {
    public static void main(String[] args) {
        Queue<String> queue = new Queue<>();
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < q; i++){
            String[] split = scanner.nextLine().split(" ");
            switch (split[0]) {
                case "1" -> queue.enqueue(split[1]);
                case "2" -> queue.dequeue();
                case "3" -> queue.printTop();
            }
        }
        scanner.close();
    }
}