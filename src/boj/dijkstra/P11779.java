package boj.dijkstra;

import java.io.*;
import java.util.*;

public class P11779 {

    static int n, m;
    static ArrayList<int[]>[] related;
    static int[] prev;
    static long[] dist;
    static long INF = Long.MAX_VALUE;

    public static class Node {

        int node;
        long dist;

        public Node(int node, long dist) {
            this.node = node;
            this.dist = dist;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());
        m = Integer.parseInt(br.readLine());

        prev = new int[n + 1];
        dist = new long[n + 1];
        Arrays.fill(dist, INF);

        related = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            related[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            related[s].add(new int[]{e, v});
        }

        String[] targets = br.readLine().split(" ");
        int startNode = Integer.parseInt(targets[0]);
        int endNode = Integer.parseInt(targets[1]);

        dijkstra(startNode);
        System.out.println(dist[endNode]);

        int index = endNode;
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        while (true) {
            stack.push(index);
            if ( index == startNode) break;
            index = prev[index];
        }
        System.out.println(stack.size());

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop()).append(" ");
        }
        System.out.println(sb);
    }

    public static void dijkstra(int start) {
        // { node, dist }
        PriorityQueue<Node> pq = new PriorityQueue<>((o1, o2) -> Long.compare(o1.dist, o2.dist));
        dist[start] = 0;
        pq.offer(new Node(start, dist[start]));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            if (cur.dist > dist[cur.node]) continue;

            for (int[] next : related[cur.node]) {
                int nextNode = next[0];
                long nDist = cur.dist + next[1];
                if (nDist < dist[nextNode]) {
                    dist[nextNode] = nDist;
                    prev[nextNode] = cur.node;
                    pq.offer(new Node(nextNode, nDist));
                }
            }
        }
    }
}
