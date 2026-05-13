package boj.backtracking;

import java.io.*;
import java.util.*;

public class P10819 {

    static int[] selected, A;
    static boolean[] used;
    static int N, maxValue = -1;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        A = new int[N];
        selected = new int[N];
        used = new boolean[N];

        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        backtrack(0);

        System.out.println(maxValue);
    }

    public static void backtrack(int depth) {
        if (depth == N) {
            maxValue = Math.max(maxValue, calculate());
            return;
        }

        for (int i = 0; i < N; i++) {
            if ( !used[i] ){
                used[i] = true;
                selected[depth] = A[i];

                backtrack(depth + 1);

                used[i] = false;
                selected[depth] = 0;
            }
        }
    }

    public static int calculate() {
        int sum = 0;

        for (int i = 0; i < N - 1; i++) {
            sum += Math.abs(selected[i] - selected[i + 1]);
        }

        return sum;
    }
}
