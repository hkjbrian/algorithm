package boj.data_structure.stack_queue;

import java.util.*;
import java.io.*;

public class P18115 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] O = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            O[i] = Integer.parseInt(st.nextToken());
        }

        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 1; i <= N; i++) {
            int order = O[N - i];

            if (order == 1) {
                deque.offerFirst(i);
            }
            if (order == 2) {
                int tmp = deque.removeFirst();
                deque.offerFirst(i);
                deque.offerFirst(tmp);
            }
            if (order == 3) {
                deque.offerLast(i);
            }
        }

        StringBuilder sb = new StringBuilder();

        while (!deque.isEmpty()) {
            sb.append(deque.removeFirst()).append(" ");
        }

        System.out.println(sb);
    }
}
