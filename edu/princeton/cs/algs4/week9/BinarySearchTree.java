package edu.princeton.cs.algs4.week9;

import java.util.*;

public class BinarySearchTree {
    private static void heap_dfs (HashMap<Integer,Integer> heap, Integer index){
        if (heap.containsKey(index)){
            System.out.print(heap.get(index) + " ");
            heap_dfs(heap, index * 2 + 1);
            heap_dfs(heap, index * 2 + 2);
        }
    }

    private static HashMap<Integer, Integer> BST (int[] input){
        HashMap<Integer, Integer> res = new HashMap<>();
        res.put(0, input[0]);
        for (int index = 1; input.length > index; index++){
            int parent_index = 0;
            while (true){
                //System.out.println(parent_index);
                //System.out.println(res);
                if (!res.containsKey(parent_index)){
                    res.put(parent_index, input[index]);
                    break;
                }else if (res.get(parent_index) > input[index]){
                    parent_index = parent_index * 2 + 1;
                }else {
                    parent_index = parent_index * 2 + 2;
                }
            }
        }
        return res;
    }

    private static int LCA (HashMap<Integer, Integer> heap, int[] v){
        int v1 = v[0];
        int v2 = v[1];
        int index = 0;
        while (heap.containsKey(index)){
            //System.out.println(index);
            if (heap.get(index) < v1 && heap.get(index) < v2){
                index = index * 2 + 2;
            }else if (heap.get(index) > v1 && heap.get(index) > v2){
                index = index * 2 + 1;
            }else{
                return index;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
        int[] v = Arrays.stream(scanner.nextLine().split(" "))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
        HashMap<Integer, Integer> heap = BST(numbers);
        //System.out.println(heap);
        //System.out.println(LCA(heap, v));
        System.out.println(heap.get(LCA(heap, v)));
        scanner.close();
    }
}