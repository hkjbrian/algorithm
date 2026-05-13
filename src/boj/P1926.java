package boj;

import java.util.*;
import java.io.*;

public class P1926 {

    static int[][] grid;
    static boolean[][] visited;
    static int[] dRow = {-1, 1, 0, 0};
    static int[] dCol = {0, 0, -1, 1};
    static int N, M;
    static int paintCount = 0;
    static int maxWidth = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        grid = new int[N][M];
        visited = new boolean[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    paintCount++;
                    int width = bfs(i, j);
                    maxWidth = Math.max(maxWidth, width);
                }
            }
        }

        System.out.println(paintCount);
        System.out.println(maxWidth);
    }

    public static int bfs(int startRow, int startCol) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{startRow, startCol});
        visited[startRow][startCol] = true;

        int width = 1;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int row = cur[0];
            int col = cur[1];

            for (int i = 0; i < 4; i++) {
                int nRow = row + dRow[i];
                int nCol = col + dCol[i];

                if (isValidPos(nRow, nCol) && !visited[nRow][nCol] && grid[nRow][nCol] == 1) {
                    visited[nRow][nCol] = true;
                    queue.offer(new int[]{nRow, nCol});
                    width++;
                }
            }
        }

        return width;
    }

    public static boolean isValidPos(int row, int col) {
        return 0 <= row && row < N && 0 <= col && col < M;
    }
}