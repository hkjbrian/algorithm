package boj.graph;

import java.io.*;
import java.util.*;

public class P2638 {

    public static int N, M, cheeseTotal = 0;
    public static int[][] grid;
    public static boolean[][] visited;
    public static int[] dRow = {-1, 1, 0, 0}, dCol = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        grid = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
                if (grid[i][j] == 1) cheeseTotal++;
            }
        }

        int time = 0;
        while (cheeseTotal > 0) {
            time++;
            visited = new boolean[N][M];
            DFS(0, 0);

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if ( grid[i][j] == 1 && isOutside(i, j)) {
                        cheeseTotal--;
                        grid[i][j] = 0;
                    }
                }
            }
        }

        System.out.println(time);
    }

    public static void DFS(int row, int col) {
        visited[row][col] = true;

        for (int i = 0; i < 4; i++) {
            int nRow = row + dRow[i];
            int nCol = col + dCol[i];
            if (isValidPos(nRow, nCol) && !visited[nRow][nCol] && (grid[nRow][nCol] == 0 || grid[nRow][nCol] == 2)) {
                grid[nRow][nCol] = 2;
                DFS(nRow, nCol);
            }
        }
    }

    public static boolean isValidPos(int row, int col) {
        return 0 <= row && row < N && 0 <= col && col < M;
    }

    public static boolean isOutside(int row, int col) {

        int outsideBlockCount = 0;

        for (int i = 0; i < 4; i++) {
            int nRow = row + dRow[i];
            int nCol = col + dCol[i];

            if (isValidPos(nRow, nCol) && grid[nRow][nCol] == 2) {
                outsideBlockCount++;
            }
        }

        return outsideBlockCount >= 2;
    }
}
