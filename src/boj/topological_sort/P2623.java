package boj.topological_sort;

import java.io.*;
import java.util.*;

public class P2623 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        // 진입 차수 배열 초기화
        int[] D = new int[N + 1];

        // 인접 리스트 초기화
        ArrayList<Integer>[] related = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) {
            related[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            // 가수 정보 초기화
            int count = Integer.parseInt(st.nextToken());
            int[] singer = new int[count];
            for (int j = 0; j < count; j++) {
                singer[j] = Integer.parseInt(st.nextToken());
            }
            // 가수 정보 바탕 인접 리스트 / 진입 차수 정보 저장
            for (int j = 0; j < count - 1; j++) {
                related[singer[j]].add(singer[j + 1]);
                D[singer[j + 1]]++;
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 1; i <= N; i++) {
            if (D[i] == 0) {
                queue.offer(i);
            }
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            sb.append(cur).append("\n");
            count++;

            for (int next : related[cur]) {
                D[next]--;
                if (D[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (count != N) System.out.println(0);
        else System.out.println(sb);
    }

}
