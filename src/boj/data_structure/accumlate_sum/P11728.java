package boj.data_structure.accumlate_sum;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class P11728 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] A = new int[N];
        int[] B = new int[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) {
            B[i] = Integer.parseInt(st.nextToken());
        }

        StringBuilder sb = new StringBuilder();
        int pA = 0;
        int pB = 0;
        for (int i = 0; i < N + M; i++) {
            if (pA == N) {
                sb.append(B[pB++]).append(" ");
                continue;
            }
            if (pB == M) {
                sb.append(A[pA++]).append(" ");
                continue;
            }

            if (A[pA] <= B[pB]) {
                sb.append(A[pA++]);
            }else{
                sb.append(B[pB++]);
            }
            sb.append(" ");
        }

        System.out.println(sb.toString());
    }
}
