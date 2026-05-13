package boj.graph;

import java.io.*;
import java.util.*;

public class P1647 {

    // {s, e, v}
    static ArrayList<int[]> edgeList;
    static int[] D;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        // 엣지 리스트 초기화
        edgeList = new ArrayList<>();

        // 유니온 파인드 집합 배열 초기화
        D = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            D[i] = i;
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int S = Integer.parseInt(st.nextToken());
            int E = Integer.parseInt(st.nextToken());
            int V = Integer.parseInt(st.nextToken());
            edgeList.add(new int[]{S, E, V});
            edgeList.add(new int[]{E, S, V});
        }

        edgeList.sort((o1, o2) -> o1[2] - o2[2]);

        // MST 구성 진행
        int totalValue = 0;
        int totalEdge = 0;
        for (int[] edge : edgeList) {
            // 서로 다른 집합이라면
            int S = edge[0] , E = edge[1];
            int findS = find(S), findE = find(E);

            if (findS != findE) {
                if (totalEdge == N - 2) break;

                union(findS, findE);
                totalValue += edge[2];
                totalEdge++;
            }
        }

        System.out.println(totalValue);
    }

    public static void union(int nodeA, int nodeB) {
        int A = find(nodeA);
        int B = find(nodeB);

        if (A < B) {
            D[A] = B;
        } else {
            D[B] = A;
        }
    }

    public static int find(int node) {
        if (D[node] == node) return node;
        return D[node] = find(D[node]);
    }
}
