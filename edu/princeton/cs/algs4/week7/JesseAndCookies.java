package edu.princeton.cs.algs4.week7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class JesseAndCookies {
    public static int cookies(int k, List<Integer> A) {
        PriorityQueue<Integer> minQueue = new PriorityQueue<>(A);
        int res = 0;
        while (minQueue.size() > 1 & minQueue.peek() < k){
            res += 1;
            minQueue.offer(minQueue.poll() + minQueue.poll() * 2);
        }
        if (minQueue.peek() >= k){
            return res;
        }
        return -1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int k = Integer.parseInt(firstMultipleInput[1]);

        List<Integer> A = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        int result = cookies(k, A);
        bufferedReader.close();
    }
}
