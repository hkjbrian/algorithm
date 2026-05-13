package boj.backtracking;

import java.io.*;
import java.util.*;

public class P15663 {

    static int N, M;
    static String[] arr;
    static boolean[] selected;
    static TreeSet<String> resultSet = new TreeSet<>();
    static StringBuilder sb = new StringBuilder();


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        arr = new String[N];
        M = Integer.parseInt(st.nextToken());
        selected = new boolean[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = st.nextToken();
        }

        Arrays.sort(arr);

        backtrack(0,"");

        StringBuilder sb = new StringBuilder();
        for (String str : resultSet) {
            sb.append(str).append("\n");
        }

        System.out.println(sb);
    }

    public static void backtrack(int depth, String current) {
        if (depth == M) {
            resultSet.add(current.trim());
            return;
        }

        for (int i = 0; i < N; i++) {
            if (!selected[i]) {
                selected[i] = true;
                backtrack(depth + 1, current + arr[i] + " ");
                selected[i] = false;
            }
        }
    }

}
