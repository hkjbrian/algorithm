package boj.search;

import java.io.*;
import java.util.*;

public class P1743 {

    static int N, M;
    static int[][] map;
    static boolean[][] visited;
    static int[] dRow = {-1, 1, 0, 0}, dCol = {0, 0, -1, 1};
    static int maxCount = 0;
    static int count;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        map = new int[N][M];
        visited = new boolean[N][M];

        for (int k = 0; k < K; k++) {
            st = new StringTokenizer(br.readLine());
            int row = Integer.parseInt(st.nextToken()) - 1;
            int col = Integer.parseInt(st.nextToken()) - 1;
            map[row][col] = 1;
        }



        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (!visited[i][j] && map[i][j] == 1) {
                    count = 1;
                    DFS(i, j);
                    maxCount = Math.max(maxCount, count);
                }
            }
        }
        System.out.println(maxCount);
    }

    public static void DFS(int row, int col) {
        visited[row][col] = true;

        for (int i = 0; i < 4; i++) {
            int nRow = row + dRow[i];
            int nCol = col + dCol[i];

            if (isValidPos(nRow, nCol) && !visited[nRow][nCol] && map[nRow][nCol] == 1) {
                count++;
                DFS(nRow, nCol);
            }
        }
    }

    public static boolean isValidPos(int row, int col) {
        return 0 <= row && row < N && 0 <= col && col < M;
    }
}
