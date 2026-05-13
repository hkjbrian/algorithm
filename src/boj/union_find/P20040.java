package boj.union_find;

import java.io.*;
import java.util.*;

public class P20040 {

    public static int[] parent;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 1; i <= m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if (isSame(a, b)) {
                System.out.println(i);
                return;
            }else {
                union(a, b);
            }
        }

        System.out.println(0);
    }

    public static void union(int nodeA, int nodeB) {
        int a = find(nodeA);
        int b = find(nodeB);

        if ( a == b ) return;

        if ( a < b ){
            parent[b] = a;
        }else{
            parent[a] = b;
        }
    }

    public static int find(int node) {
        if (parent[node] == node) return node;

        return parent[node] = find(parent[node]);
    }

    public static boolean isSame(int nodeA, int nodeB) {
        return find(nodeA) == find(nodeB);
    }

}
