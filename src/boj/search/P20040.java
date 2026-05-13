package boj.search;

import java.io.*;
import java.util.*;

public class P20040 {

    static int n, m;
    static ArrayList<Integer>[] graph;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        int index = 0 ;

        for (int i = 1; i <= m; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            if (!graph[e].isEmpty() && !graph[s].isEmpty()) {
                index = i;
                break;
            }
            graph[e].add(s);
            graph[s].add(e);
        }

        System.out.println(index);
    }
}
