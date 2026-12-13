package GreedyAlgorithm;

import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapsack {
    public static void main(String[] args) {
        int value[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int w = 50;

        double[][] activity = new double[value.length][2];

        for (int i = 0; i < value.length; i++) {
            activity[i][1] = (double) value[i] / weight[i]; // ratio
            activity[i][0] = i; // index
        }

        Arrays.sort(activity, Comparator.comparingDouble(a -> -a[1]));

        int capacity = w;
        double finalValue = 0;

        for (int i = 0; i < activity.length; i++) {
            int idx = (int) activity[i][0];
            if (capacity >= weight[idx]) {
                finalValue += value[idx];
                capacity -= weight[idx];
            } else {
                finalValue += activity[i][1] * capacity;
                break;
            }
        }

        System.out.println("Final value is : " + finalValue);
    }
}
