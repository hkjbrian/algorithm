package boj.brute_force;

import java.util.*;
import java.io.*;

public class P1182 {

    static int N, S, count = 0;
    static int[] A;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());

        A = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        bf(0, 0, 0);

        System.out.println(count);
    }

    public static void bf(int depth, int sum, int used) {
        if (depth == N ) {
            if (used > 0 && sum == S) count++;
            return;
        }

        bf(depth + 1, sum, used);
        bf(depth + 1, sum + A[depth], used + 1);
    }

}
