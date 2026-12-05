package edu.princeton.cs.algs4.week5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class QuickSort {
    private static void printList(List<Integer> arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    private static void swap (List<Integer> arr, int a, int b){
        Integer value_a = arr.get(a);
        arr.set(a, arr.get(b));
        arr.set(b, value_a);
    }

    public static List<Integer> partionQuickSort(List<Integer> arr) {
        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> equal = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();
        int pivot = arr.get(0);
        equal.add(pivot);
        for (int i = 1; i < arr.size(); i++){
            int current = arr.get(i);
            if (current < pivot){
                left.add(current);
            }else if (current > pivot){
                right.add(current);
            }else{
                equal.add(current);
            }
        }
        ArrayList<Integer> combined = new ArrayList<>(left);
        combined.addAll(equal);
        combined.addAll(right);
        return combined;
    }

    public static List<Integer> quickSort(List<Integer> arr) {
        int n = arr.size();
        if (n > 0){
            Integer p = arr.get(0);
            int low = 1;
            int high = n - 1;
            while (high > low){
                while (low < high & arr.get(low) < p){
                    low += 1;
                }
                while (low < high & arr.get(high) > p){
                    high -= 1;
                }
                if (arr.get(low) >= arr.get(high)){
                    swap(arr, low, high);
                }
            }
            if (arr.get(low) > p){
                swap(arr, 0, low - 1);
            }else {
                swap(arr, 0, low);
            }
        }
        return arr;
    }


    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> result = quickSort(arr);
        printList(result);

        bufferedReader.close();
    }
}
