package boj.greedy;

import java.io.*;
import java.util.*;

public class P2170 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int[][] A = new int[N][2];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            A[i][0] = Integer.parseInt(st.nextToken());
            A[i][1] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(A, (o1, o2) -> {
            if (o1[0] == o2[0]) return o1[1] - o2[1];
            return o1[0] - o2[0];
        });

        int start = Integer.MIN_VALUE;
        int end = Integer.MIN_VALUE;
        int sum = 0 ;

        for (int i = 0; i < N; i++) {
            // 안겹치면 ? 새 구간 시작
            if (A[i][0] > end) {
                sum += end - start;
                start = A[i][0];
                end = A[i][1];
            } else { // 겹치면 확장
                end = Math.max(end, A[i][1]);
            }
        }

        sum += end - start;

        System.out.println(sum);
    }
}
