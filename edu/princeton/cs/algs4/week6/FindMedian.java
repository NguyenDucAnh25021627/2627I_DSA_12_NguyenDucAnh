package edu.princeton.cs.algs4.week6;

import java.io.*;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class FindMedian {

    private static void swap (List<Integer> arr, int a, int b){
        Integer value_a = arr.get(a);
        arr.set(a, arr.get(b));
        arr.set(b, value_a);
    }

    public  static int partitioning (List<Integer> arr, int lowR, int high){
        int p = arr.get(lowR);
        int store = lowR + 1;

        for (int i = lowR + 1; i <= high; i++) {
            if (arr.get(i) < p) {
                swap(arr, store, i);
                store++;
            }
        }

        int pivotPos = store - 1;
        swap(arr, lowR, pivotPos);
        return pivotPos;
    }

    public static int findMedian(List<Integer> arr) throws InterruptedException {
        int n = arr.size();
        int median_index = Math.floorDiv(n, 2);
        int low = 0;
        int high = n - 1;
        int pivot_to_index = 0;
        while (pivot_to_index != median_index){
            pivot_to_index = partitioning(arr, low, high);
            System.out.println(arr);
            System.out.println(low + " " + pivot_to_index + " " + high);
            Thread.sleep(2000);
            if (pivot_to_index > median_index){
                high = pivot_to_index - 1;
            }else {
                low = pivot_to_index + 1;
            }
        };
        return arr.get(pivot_to_index);
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());
        System.out.println("should run");
        System.out.println(findMedian(arr));

        bufferedReader.close();
    }

}
