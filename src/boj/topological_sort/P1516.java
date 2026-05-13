package boj.topological_sort;

import java.io.*;
import java.util.*;

public class P1516 {

    static int[] V, D;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        V = new int[N + 1];
        D = new int[N + 1];
        ArrayList<Integer>[] related = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) {
            related[i] = new ArrayList<>();
        }

        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            V[i] = Integer.parseInt(st.nextToken());

            while (true) {
                int num = Integer.parseInt(st.nextToken());
                if (num == -1) break;
                related[num].add(i);
                D[i]++;
            }
        }

        // 완성 시간이 더 빠른 것을 먼저 내보내기
        PriorityQueue<Integer> pq = new PriorityQueue<>((o1, o2) -> {
            return V[o1] - V[o2];
        });
        for (int i = 1; i <= N; i++) {
            if (D[i] == 0) {
                pq.offer(i);
            }
        }

        int[] result = new int[N + 1];
        while (!pq.isEmpty()) {
            int node = pq.poll();
            result[node] = V[node];

            for (int next : related[node]) {
                D[next]--;
                if (D[next] == 0) {
                    V[next] += V[node];
                    pq.offer(next);
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            sb.append(result[i]).append("\n");
        }

        System.out.println(sb);
    }

}
