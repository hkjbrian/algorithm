package boj.search;

import java.io.*;
import java.util.*;

public class P10451 {

    static ArrayList<Integer>[] graph;
    static boolean[] visited;
    static boolean[] onStack;
    static boolean hasCycle;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for (int t = 0; t < T; t++) {
            int N = Integer.parseInt(br.readLine());

            graph = new ArrayList[N + 1];
            visited = new boolean[N + 1];
            onStack = new boolean[N + 1];

            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 1; i <= N; i++) {
                graph[i] = new ArrayList<>();
                graph[i].add(Integer.parseInt(st.nextToken()));
            }

            int cycleCount = 0 ;
            for (int i = 1; i <= N; i++) {
                if (!visited[i]) {
                    hasCycle = false;
                    DFS(i);
                    if(hasCycle) cycleCount ++;
                }
            }

            System.out.println(cycleCount);
        }
    }

    public static void DFS(int node) {
        visited[node] = true;
        onStack[node] = true;

        for (Integer next : graph[node]) {
            if (!visited[next]) {
                DFS(next);
            }else if(onStack[next]){
                hasCycle = true;
            }
        }

        onStack[node] = false;
    }
}
