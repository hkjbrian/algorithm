package boj.backtracking;

import java.io.*;
import java.util.*;

public class P2529 {

    static int k;
    static ArrayList<String> results = new ArrayList<>();
    static boolean[] used;
    static String[] A;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        k = Integer.parseInt(br.readLine());

        A = new String[k];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < k; i++) {
            A[i] = st.nextToken();
        }

        for (int i = 0; i <= 9; i++) {
            used = new boolean[10];
            used[i] = true;
            backtrack(1, i, String.valueOf(i));
        }

        Collections.sort(results);

        System.out.println(results.get(results.size() - 1));
        System.out.println(results.get(0));
    }

    public static void backtrack(int depth, int lastNum, String num) {
        if (depth == k + 1) {
            results.add(num);
            return;
        }

        for (int i = 0; i <= 9; i++) {
            if (!used[i] && check(depth, lastNum, i)) {
                used[i] = true;
                backtrack(depth + 1, i, num + i);
                used[i] = false;
            }
        }
    }

    public static boolean check(int depth, int lastNum, int newNum) {
        return (A[depth - 1].equals("<") && (lastNum < newNum)) || (A[depth - 1].equals(">") && (lastNum > newNum));
    }
}
