/******************************************************************************
 *  Compilation:  javac DoublingTest.java
 *  Execution:    java DoublingTest
 *  Dependencies: ThreeSum.java Stopwatch.java StdRandom.java StdOut.java
 *
 *  % java DoublingTest
 *      250     0.0
 *      500     0.0
 *     1000     0.1
 *     2000     0.6
 *     4000     4.5
 *     8000    35.7
 *  ...
 *
 ******************************************************************************/

package edu.princeton.cs.algs4;

import java.awt.*;

/**
 *  The {@code DoublingTest} class provides a client for measuring
 *  the running time of a method using a doubling test.
 *  <p>
 *  For additional documentation, see <a href="https://algs4.cs.princeton.edu/14analysis">Section 1.4</a>
 *  of <i>Algorithms, 4th Edition</i> by Robert Sedgewick and Kevin Wayne.
 *
 *  @author Robert Sedgewick
 *  @author Kevin Wayne
 */
public class DoublingTest {
    private static final int MAXIMUM_INTEGER = 1000000;

    // This class should not be instantiated.
    private DoublingTest() { }

    /**
     * Returns the amount of time to call {@code ThreeSum.count()} with <em>n</em>
     * random 6-digit integers.
     * @param n the number of integers
     * @return amount of time (in seconds) to call {@code ThreeSum.count()}
     *   with <em>n</em> random 6-digit integers
     */
    public static double timeTrial(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = StdRandom.uniformInt(-MAXIMUM_INTEGER, MAXIMUM_INTEGER);
        }
        Stopwatch timer = new Stopwatch();
        int ignore = ThreeSum.count(a);
        return timer.elapsedTime();
    }

    private static double log2(double x) {
        return Math.log(x) / Math.log(2);
    }

    /**
     * Prints table of running times to call {@code ThreeSum.count()}
     * for arrays of size 250, 500, 1000, 2000, and so forth.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {
        int maxTrials = 20;
        double[] nValues = new double[maxTrials];
        double[] timeValues = new double[maxTrials];

        int trialCount = 0;

        for (int n = 250; true; n += n) {
            double time = timeTrial(n);
            StdOut.printf("%7d %7.1f\n", n, time);

            nValues[trialCount] = n;
            timeValues[trialCount] = time;
            trialCount++;

            // Chỉ vẽ đồ thị khi time > 0 để tránh lỗi log(0)
            if (time > 0.0001) {
                drawStandardPlot(nValues, timeValues, trialCount);
                drawLogLogPlot(nValues, timeValues, trialCount);
            }
        }
    }

    /**
     * Vẽ Đồ thị chuẩn (Standard Plot: N vs Time)
     */
    private static void drawStandardPlot(double[] nValues, double[] timeValues, int count) {
        double maxN = nValues[count - 1];
        double maxTime = timeValues[count - 1];

        // Đặt tỉ lệ sao cho đồ thị chiếm diện tích lớn và đẹp mắt
        StdDraw.setXscale(-0.05 * maxN, maxN * 1.05);
        StdDraw.setYscale(-0.05 * maxTime, maxTime * 1.05);
        StdDraw.clear();

        // Vẽ các đường nối và điểm
        StdDraw.setPenColor(Color.GRAY);
        StdDraw.setPenRadius(0.002);
        for (int i = 0; i < count - 1; i++) {
            StdDraw.line(nValues[i], timeValues[i], nValues[i + 1], timeValues[i + 1]);
        }

        StdDraw.setPenColor(Color.RED);
        StdDraw.setPenRadius(0.015);
        for (int i = 0; i < count; i++) {
            StdDraw.point(nValues[i], timeValues[i]);
        }
    }

    /**
     * Vẽ Đồ thị Log-Log (Log-Log Plot: lg(N) vs lg(Time))
     */
    private static void drawLogLogPlot(double[] nValues, double[] timeValues, int count) {
        // Xác định vị trí điểm có thời gian hợp lệ đầu tiên (tránh log của 0)
        int startIndex = 0;
        while (startIndex < count && timeValues[startIndex] <= 0) {
            startIndex++;
        }

        if (startIndex >= count) return;

        double minLogN = log2(nValues[startIndex]);
        double maxLogN = log2(nValues[count - 1]);

        double minLogTime = log2(timeValues[startIndex]);
        double maxLogTime = log2(timeValues[count - 1]);

        // Đặt lề để đồ thị luôn căng rộng trên màn hình
        double xPadding = (maxLogN - minLogN) * 0.05;
        double yPadding = (maxLogTime - minLogTime) * 0.05;

        if (xPadding == 0) xPadding = 1.0;
        if (yPadding == 0) yPadding = 1.0;

        StdDraw.setXscale(minLogN - xPadding, maxLogN + xPadding);
        StdDraw.setYscale(minLogTime - yPadding, maxLogTime + yPadding);

        // Nối đường tuyến tính (trên thang log-log)
        StdDraw.setPenColor(Color.GRAY);
        StdDraw.setPenRadius(0.002);
        for (int i = startIndex; i < count - 1; i++) {
            if (timeValues[i] > 0 && timeValues[i + 1] > 0) {
                StdDraw.line(log2(nValues[i]), log2(timeValues[i]), log2(nValues[i + 1]), log2(timeValues[i + 1]));
            }
        }

        // Vẽ điểm
        StdDraw.setPenColor(Color.BLUE);
        StdDraw.setPenRadius(0.015);
        for (int i = startIndex; i < count; i++) {
            if (timeValues[i] > 0) {
                StdDraw.point(log2(nValues[i]), log2(timeValues[i]));
            }
        }
    }
}

/******************************************************************************
 *  Copyright 2002-2025, Robert Sedgewick and Kevin Wayne.
 *
 *  This file is part of algs4.jar, which accompanies the textbook
 *
 *      Algorithms, 4th edition by Robert Sedgewick and Kevin Wayne,
 *      Addison-Wesley Professional, 2011, ISBN 0-321-57351-X.
 *      http://algs4.cs.princeton.edu
 *
 *
 *  algs4.jar is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  algs4.jar is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with algs4.jar.  If not, see http://www.gnu.org/licenses.
 ******************************************************************************/
