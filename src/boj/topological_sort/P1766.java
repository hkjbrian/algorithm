package boj.topological_sort;

import java.io.*;
import java.util.*;

public class P1766 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] related = new ArrayList[N + 1];
        int[] D = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            related[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());

            related[s].add(e);
            D[e]++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 1; i <= N; i++) {
            if ( D[i] == 0 ) pq.offer(i);
        }

        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int node = pq.poll();
            sb.append(node).append(" ");
            for (int next : related[node]) {
                D[next] --;
                if (D[next] == 0) {
                    pq.offer(next);
                }
            }
        }
        System.out.println(sb);
    }

}
