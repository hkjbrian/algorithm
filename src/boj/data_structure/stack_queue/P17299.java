package boj.data_structure.stack_queue;

import java.util.*;
import java.io.*;

public class P17299 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] A = new int[N];
        int[] C = new int[N];
        int[] NGF = new int[N];
        Arrays.fill(NGF, -1);
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            hashMap.put(A[i], hashMap.getOrDefault(A[i], 0) + 1);
        }

        for (int i = 0; i < N; i++) {
            C[i] = hashMap.get(A[i]);
        }

        for (int i = 0; i < N; i++) {
            while (!stack.isEmpty() && C[stack.peek()] < C[i]) {
                int index = stack.pop();
                NGF[index] = A[i];
            }

            stack.push(i);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            sb.append(NGF[i]).append(" ");
        }

        System.out.println(sb);
    }
}
