package edu.princeton.cs.algs4.week4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class InsertionSort {
    private static void printList(List<Integer> arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void insertionSort1(int n, List<Integer> arr) {
        // Write your code here
        int x = arr.get(n - 1);
        int ri = 0;
        for (int i = n - 2; i >= 0 ; i--){
            int current = arr.get(i);
            if (current < x){
                ri = i + 1;
                break;
            }else{
                arr.set(i + 1, current);
            }
            printList(arr);
        }
        arr.set(ri, x);
        printList(arr);
    }

    public static void insertionSort2(int n, List<Integer> arr) {
        for (int i = 2; n >= i; i++){
            int x = arr.get(i - 1);
            int ri = 0;
            for (int j = i - 2; j >= 0 ; j--){
                int current = arr.get(j);
                if (current < x){
                    ri = j + 1;
                    break;
                }else{
                    arr.set(j + 1, current);
                }
            }
            arr.set(ri, x);
            printList(arr);
        }
    }
    

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        //INPUT n
        //INPUT n amount of element in array seperated by space
        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        insertionSort1(n, arr);

        bufferedReader.close();
    }
}
