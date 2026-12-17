package edu.princeton.cs.algs4.week11;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Pair {
    public static int pairs(int k, List<Integer> arr) {
        Set<Integer> seen = new HashSet<>(arr);
        int count = 0;

        for (int num : seen) {
            if (seen.contains(num + k)) {
                count++;
            }
        }

        return count;
    }
}
