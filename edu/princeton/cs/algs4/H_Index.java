package edu.princeton.cs.algs4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

public class H_Index {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 6;//Integer.parseInt(scanner.nextLine());
        int[] numbers = new int[n];
        HashMap<Integer, Integer> count = new HashMap<>();
        // Read the N space-separated numbers into the array
        int[] inputs = {3, 10, 3, 5, 7, 8};

        for (int i = 0; i < n; i++) {
            numbers[i] = inputs[i];//scanner.nextInt();
            if (count.containsKey(numbers[i])){
                count.put(numbers[i], count.remove(numbers[i]) + 1);
            }else {
                count.put(numbers[i], 1);
            }
        }
        int[] unique = Arrays.stream(numbers)
                .distinct()                      // Removes duplicates
                .boxed()                         // Converts int to Integer
                .sorted(Comparator.reverseOrder()) // Sorts descending
                .mapToInt(Integer::intValue)     // Converts back to int
                .toArray();                      // Collects into an array

        int addon = -count.get(unique[0]);
        for (int num: unique){
            addon += count.get(num);
            count.put(num, count.remove(num) + addon);
        }

        int res = 0;
        System.out.println(count);
        for (int num: unique) {
            Integer value = count.get(num);
            if(num < value){
                break;
            };
            res = value;
        }
        System.out.println(res);
        scanner.close();
    }
}
