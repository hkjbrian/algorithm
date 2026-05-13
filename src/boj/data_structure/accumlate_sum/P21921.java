package boj.data_structure.accumlate_sum;

import java.io.*;
import java.util.*;

public class P21921 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());

        int[] A = new int[N + 1];
        int[] S = new int[N + 1];

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            S[i] = A[i] + S[i - 1];
        }

        int max = 0 ;
        int count = 0 ;
        for (int i = 0; i <= N - X; i++) {
            int sum = S[i + X] - S[i];
            if ( sum > max) {
                max = sum;
                count = 1;
            } else if (sum == max) {
                count ++;
            }
        }

        if (max == 0) {
            System.out.println("SAD");
            return;
        }

        System.out.println(max);
        System.out.println(count);
    }
}
