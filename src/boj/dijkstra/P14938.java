package boj.dijkstra;

import java.io.*;
import java.util.*;

public class P14938 {

    static int n, m, r;
    static int INF = 1_000_000_000;
    static ArrayList<int[]>[] related;
    static int[] item;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        r = Integer.parseInt(st.nextToken());

        // 지역별 아이템 개수
        item = new int[n + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            item[i] = Integer.parseInt(st.nextToken());
        }

        // 인접 리스트 구성
        related = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            related[i] = new ArrayList<>();
        }
        for (int i = 0; i < r; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int l = Integer.parseInt(st.nextToken());

            related[a].add(new int[]{b, l});
            related[b].add(new int[]{a, l});
        }

        int ans = 0;
        // 모든 출발 지점에 대해서 다익스트라 진행
        for (int i = 1; i <= n; i++) {
            ans = Math.max(ans, dijkstra(i));
        }

        System.out.println(ans);
    }

    // 다익스트라 결과로 최대 아이템 개수를 반환한다.
    public static int dijkstra(int start) {

        int[] dist = new int[n + 1];
        Arrays.fill(dist, INF);

        dist[start] = 0;

        // {node, dist}
        PriorityQueue<int[]> pq = new PriorityQueue<>((o1,o2) -> o1[1] -o2[1]);
        pq.offer(new int[]{start, dist[start]});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cNode = cur[0];
            int cDist = cur[1];

            if ( cDist > dist[cNode]) continue;

            for (int[] next : related[cNode]) {
                int nNode = next[0];
                int value = next[1];

                int nDist = cDist + value;
                if ( nDist < dist[nNode]){
                    dist[nNode] = nDist;
                    pq.offer(new int[]{nNode, nDist});
                }
            }
        }

        int sum = 0 ;
        for (int i = 1; i <= n; i++) {
            if ( dist[i] <= m) sum += item[i];
        }

        return sum;
    }
}
