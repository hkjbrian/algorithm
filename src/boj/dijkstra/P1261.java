package boj.dijkstra;

import java.util.*;
import java.io.*;

public class P1261 {

    static int N, M;
    static int[][] grid, dist;
    static final int INF = Integer.MAX_VALUE;
    static final int[] dRow = {-1, 1, 0, 0}, dCol = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        grid = new int[N][M];
        dist = new int[N][M];

        for (int i = 0; i < N; i++) {
            String[] inputs = br.readLine().split("");
            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(inputs[j]);
                dist[i][j] = INF;
            }
        }

        zeroOneBFS();

        System.out.println(dist[N - 1][M - 1]);
    }

    public static void zeroOneBFS() {
        Deque<int[]> deque = new ArrayDeque<>();
        dist[0][0] = 0;
        deque.offer(new int[]{0, 0});

        while (!deque.isEmpty()) {
            int[] pos = deque.pollFirst();
            int row = pos[0];
            int col = pos[1];

            for (int i = 0; i < 4; i++) {
                int nRow = row + dRow[i];
                int nCol = col + dCol[i];

                if (!isValidPos(nRow, nCol)) continue;

                int nextDist = dist[row][col] + grid[row][col];

                if (dist[nRow][nCol] > nextDist) {
                    dist[nRow][nCol] = nextDist;

                    if (grid[nRow][nCol] == 0) {
                        deque.offerFirst(new int[]{nRow, nCol});
                    }else{
                        deque.offerLast(new int[]{nRow, nCol});
                    }
                }
            }

        }
    }

    public static boolean isValidPos(int row, int col){
        return 0 <= row && row < N && 0 <= col && col < M;
    }

}
