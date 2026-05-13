package boj.graph;

import java.io.*;
import java.util.*;

public class P1240 {

    static int N, M;
    // { s, e, v }
    static ArrayList<int[]>[] related;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        related = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) {
            related[i] = new ArrayList<>();
        }

        for (int i = 0; i < N - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            related[s].add(new int[]{e, v});
            related[e].add(new int[]{s, v});
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            sb.append(BFS(s,e)).append("\n");
        }

        System.out.println(sb);
    }

    public static int BFS(int start, int end) {
        boolean[] visited = new boolean[N + 1];
        int[] dist = new int[N + 1];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[start] = true;
        queue.add(start);

        dist[start] = 0 ;
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            if ( cur == end ) return dist[end];

            for (int[] next : related[cur]) {
                int nextNode = next[0];
                int value = next[1];
                if (!visited[nextNode]) {
                    dist[nextNode] = dist[cur] + value;
                    visited[nextNode] = true;
                    queue.add(nextNode);
                }
            }
        }

        return - 1;
    }

}
