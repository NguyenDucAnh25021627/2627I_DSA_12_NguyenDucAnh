package edu.princeton.cs.algs4;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.Queue;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class ConnectedCells {

    /*
     * Complete the 'connectedCell' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
     */
    private static int bds(List<List<Integer>> matrix, List<List<Integer>> visited,int i, int j, int max_line, int max_collum){
        int res = 1;
        Queue<Map.Entry<Integer, Integer>> q = new ArrayDeque<>();
        q.offer(Map.entry(i, j));
        while (q.isEmpty() == false){
            visited.get(i).set(j, 1);
            Map.Entry<Integer, Integer> current_pair = q.poll();
            i = current_pair.getKey();
            j = current_pair.getValue();
            for (int di = -1; di < 2; di++){
                for (int dj = -1; dj < 2; dj++){
                    int current_i = i + di;
                    int current_j = j + dj;
                    if (current_i >= 0 & current_j >= 0 & current_i < max_line & current_j < max_collum){
                        if (visited.get(current_i).get(current_j) == 0 & matrix.get(current_i).get(current_j) == 1){
                            res += 1;
                            visited.get(current_i).set(current_j, 1);
                            q.offer(Map.entry(current_i, current_j));
                        }
                    }
                }
            }
        }
        return res;
    }
    public static int connectedCell(List<List<Integer>> matrix) {
        int res = 0;
        if (matrix.isEmpty() | matrix.get(0).isEmpty()){
            return res;
        }

        int max_collum = matrix.get(0).size();
        int max_line = matrix.size();
        List<List<Integer>>  visited = new ArrayList<> ();
        for (int i = 0; i < max_line; i++){
            visited.add(new ArrayList<>());
            for (int j = 0; j< max_collum; j++){
                visited.get(i).add(0);
            }
        }

        for (int i = 0; i < max_line; i++){
            for (int j = 0; j< max_collum; j++){
                if (matrix.get(i).get(j) == 1 & visited.get(i).get(j) == 0){
                    res = Math.max(bds(matrix,visited,i,j, max_line, max_collum), res);
                }
            }
        }
        return res;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        System.out.println(connectedCell(matrix));

        bufferedReader.close();
        bufferedWriter.close();
    }
}

