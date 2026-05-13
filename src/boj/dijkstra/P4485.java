package boj.dijkstra;

import java.io.*;
import java.util.*;

public class P4485 {

    static int INF = 1_000_000_000;
    static int N;
    static int[][] grid, dist;
    static int[] dRow = {-1, 1, 0, 0}, dCol = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int count = 1;

        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            if (N == 0) break;

            grid = new int[N][N];
            dist = new int[N][N];

            for (int i = 0; i < N; i++) {
                Arrays.fill(dist[i], INF);
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < N; j++) {
                    grid[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            dist[0][0] = grid[0][0];
            dijkstra(new int[]{0, 0});

            sb.append("Problem ").append(count).append(": ").append(dist[N - 1][N - 1]).append("\n");
            count++;
        }
        System.out.println(sb);
    }

    public static void dijkstra(int[] start) {
        int sRow = start[0];
        int sCol = start[1];

        // {row, col, value}
        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o1[2] - o2[2]);
        pq.offer(new int[]{sRow, sCol, grid[sRow][sCol]});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cRow = cur[0];
            int cCol = cur[1];
            int cValue = cur[2];

            if ( cValue > dist[cRow][cCol]) continue;

            for (int i = 0; i < 4; i++) {
                int nRow = cRow + dRow[i];
                int nCol = cCol + dCol[i];

                if (isValidPos(nRow, nCol)) {
                    int nValue = cValue + grid[nRow][nCol];
                    if (nValue < dist[nRow][nCol]) {
                        dist[nRow][nCol] = nValue;
                        pq.offer(new int[]{nRow, nCol, nValue});
                    }
                }
            }
        }

    }

    public static boolean isValidPos(int row, int col) {
        return 0 <= row && row < N && 0 <= col && col < N;
    }

}
