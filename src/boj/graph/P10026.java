package boj.graph;

import java.io.*;
import java.util.*;

public class P10026 {

    static char[][] map;
    static boolean[][] visited;
    static int N;
    static int[] dRow = {-1, 1, 0, 0}, dCol = {0, 0, -1, 1};
    static int colorCount = 0, disableCount = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        map = new char[N][N];

        for (int i = 0; i < N; i++) {
            char[] inputs = br.readLine().toCharArray();
            for (int j = 0; j < N; j++) {
                map[i][j] = inputs[j];
            }
        }

        // 정상 BFS
        visited = new boolean[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j]) {
                    colorCount++;
                    BFS(i, j, map[i][j], false);
                }
            }
        }

        visited = new boolean[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j]) {
                    disableCount++;
                    BFS(i, j, map[i][j], true);
                }
            }
        }

        System.out.println(colorCount + " " + disableCount);
    }

    public static void BFS(int startRow, int startCol, char color, boolean isDisabled) {
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{startRow, startCol});

        while (!queue.isEmpty()) {
            int[] pos = queue.poll();
            int row = pos[0];
            int col = pos[1];

            for (int i = 0; i < 4; i++) {
                int nRow = row + dRow[i];
                int nCol = col + dCol[i];

                if (isValidPos(nRow, nCol) && !visited[nRow][nCol] && isValidColor(color, nRow, nCol, isDisabled)) {
                    visited[nRow][nCol] = true;
                    queue.add(new int[]{nRow, nCol});
                }
            }
        }
    }

    public static boolean isValidPos(int row, int col) {
        return 0 <= row && row < N && 0 <= col && col < N;
    }

    public static boolean isValidColor(char color, int row, int col, boolean isDisabled) {
        if (isDisabled && (color == 'R' || color == 'G')) {
            return (map[row][col] == 'R' || map[row][col] == 'G');
        } else {
            return map[row][col] == color;
        }
    }
}
