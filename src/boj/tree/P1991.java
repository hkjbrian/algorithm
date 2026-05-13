package boj.tree;

import java.io.*;
import java.util.*;

public class P1991 {

    static int[] disc, low;
    static boolean[] isCut;
    static int timer = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());

        disc = new int[N + 1];
        low = new int[N + 1];
        isCut = new boolean[N + 1];
    }

//    public static void dfs(int node, int parent) {
//        disc[node] = low[node] = ++timer;
//        int childCount = 0 ;
//
//        for (int next : boj.graph[node]) {
//            if (disc[next] == 0) {
//                childCount++;
//                dfs(next, node);
//            }
//
//            low[node] = Math.min(low[node], low[next]);
//
//            if (parent == -1) {
//                if ( childCount >= 2) isCut[node] = true;
//            }else{
//                if( low[next] >= disc[node]) isCut[node] = true;
//            }
//        }
//    }

}
