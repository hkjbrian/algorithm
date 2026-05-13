package boj.union_find;

import java.io.*;
import java.util.*;


public class P1043 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());


        boolean[] knowTruth = new boolean[N + 1];
        st = new StringTokenizer(br.readLine());
        int knowTruthNum = Integer.parseInt(st.nextToken());
        for (int i = 0; i < knowTruthNum; i++) {
            knowTruth[Integer.parseInt(st.nextToken())] = true;
        }

        int[] parent = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int total = Integer.parseInt(st.nextToken());
            for (int j = 0; j < total; j++) {

            }
        }
    }

}
