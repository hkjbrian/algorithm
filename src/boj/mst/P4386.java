package boj.mst;

import java.util.*;
import java.io.*;

public class P4386 {

    static int N;
    static int[] D;

    public static class Node {

        int start;
        int end;
        double dist;

        public Node(int start, int end, double dist) {
            this.start = start;
            this.end = end;
            this.dist = dist;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        double[][] spots = new double[N][2];
        D = new int[N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            D[i] = i;
            spots[i][0] = Double.parseDouble(st.nextToken());
            spots[i][1] = Double.parseDouble(st.nextToken());
        }

        ArrayList<Node> related = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i == j) continue;
                double dist = calDist(spots[i][0], spots[j][0], spots[i][1], spots[j][1]);
                related.add(new Node(i, j, dist));
            }
        }

        related.sort((o1, o2) -> {
            return Double.compare(o1.dist, o2.dist);
        });

        int count = 0;
        double answer = 0;
        for (Node node : related) {
            if (count == N - 1) break;

            int capA = find(node.start);
            int capB = find(node.end);

            if (capA != capB) {
                union(capA, capB);
                count++;
                answer += node.dist;
            }
        }


        System.out.printf("%.2f", answer);
    }

    public static double calDist(double x1, double x2, double y1, double y2) {
        return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }

    public static void union(int nodeA, int nodeB) {
        int capA = find(nodeA);
        int capB = find(nodeB);

        if (capA > capB) D[capB] = capA;
        else D[capA] = capB;
    }

    public static int find(int node) {
        if (node != D[node]) D[node] = find(D[node]);
        return D[node];
    }
}
