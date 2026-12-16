package edu.princeton.cs.algs4.week7;
import java.io.*;
import java.util.*;

public class Palindrome {
    private static String isPalindrome(char[] chars){
        int low = -1;
        int high = chars.length;
        while (low < high){
            low += 1;
            high -= 1;
            if (!Objects.equals(chars[low], chars[high])){
                return "No";
            };
        };
        return "Yes";
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String n = scanner.nextLine();
        char[] chars = n.toCharArray();
        System.out.println(isPalindrome(chars));
    };
}
