package boj.data_structure.array;

import java.util.*;

public class TwoDArraySort {
    public static void main(String[] args) {

        int[][] arr = {{400, 80}, {400, 95}, {300, 100}, {350, 100}};

        Arrays.sort(arr, (o1, o2) -> {
            if (o1[0] == o2[0]) return Integer.compare(o2[1],o1[1]);
            return Integer.compare(o2[0], o1[0]);
        });

        for (int[] ar : arr) {
            System.out.println(Arrays.toString(ar));
        }
    }
}
