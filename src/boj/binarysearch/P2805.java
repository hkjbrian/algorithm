package boj.binarysearch;

import java.io.*;
import java.util.*;

public class P2805 {

    static int N, M;
    static int[] Tree;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        Tree = new int[N];

        st = new StringTokenizer(br.readLine());
        int left = 0;
        int right = 0;
        for (int i = 0; i < N; i++) {
            Tree[i] = Integer.parseInt(st.nextToken());
            right = Math.max(right, Tree[i]);
        }

        int answer = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (ifPossible(mid)) {
                left = mid + 1;
                answer = mid;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(answer);
    }

    public static boolean ifPossible(int H) {
        long sum = 0;
        for (int height : Tree) {
            sum += Math.max(height - H, 0);
        }

        return sum >= M;
    }

}
