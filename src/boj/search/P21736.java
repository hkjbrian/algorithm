package boj.search;

import java.io.*;
import java.util.*;

public class P21736 {

    static int N, M;
    static char[][] map;
    static boolean[][] visited;
    static int[] dRow = {-1, 1, 0, 0}, dCol = {0, 0, -1, 1};
    static int count = 0;


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        int startRow = -1;
        int startCol = -1;
        map = new char[N][M];
        visited = new boolean[N][M];

        for (int i = 0; i < N; i++) {
            char[] inputs = br.readLine().toCharArray();
            for (int j = 0; j < M; j++) {
                map[i][j] = inputs[j];
                if (map[i][j] == 'I') {
                    startRow = i;
                    startCol = j;
                }
            }
        }

        DFS(startRow, startCol);

        System.out.println(count > 0 ? count : "TT");
    }

    public static void DFS(int row, int col) {
        visited[row][col] = true;

        if (map[row][col] == 'P') count++;

        for (int i = 0; i < 4; i++) {
            int nRow = row + dRow[i];
            int nCol = col + dCol[i];
            if (isValidPosition(nRow, nCol) && !visited[nRow][nCol] && map[nRow][nCol] != 'X') {
                DFS(nRow, nCol);
            }
        }
    }

    public static boolean isValidPosition(int row, int col) {
        return row >= 0 && row < N && col >= 0 && col < M;
    }
}
