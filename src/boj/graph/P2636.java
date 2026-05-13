package boj.graph;

import java.io.*;
import java.util.*;

public class P2636 {

    static int[][] grid;
    static boolean[][] visited;
    static int N, M;
    static int[] dRow = {-1, 1, 0, 0}, dCol = {0, 0, -1, 1};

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
            }
        }

        int time = 0;
        int lastMeltCount = 0 ;
        while (hasCheese()) {
            visited = new boolean[N][M];
            // 외부 2로 마킹
            markOutside(0, 0);

            // 1로 되어 있는 곳들 중 외부(2)와 맞닿아 있는 곳들 0 으로 변경
            lastMeltCount = meltCheese();

            time++;
        }

        System.out.println(time);
        System.out.println(lastMeltCount);
    }

    public static void markOutside(int startRow, int startCol) {
        Queue<int[]> queue = new ArrayDeque<>();

        visited[startRow][startCol] = true;
        queue.offer(new int[]{startRow, startCol});

        while (!queue.isEmpty()) {
            int[] pos = queue.poll();
            int row = pos[0];
            int col = pos[1];

            grid[row][col] = 2;

            for (int i = 0; i < 4; i++) {
                int nRow = row + dRow[i];
                int nCol = col + dCol[i];

                if (isValidPos(nRow, nCol) && !visited[nRow][nCol] && grid[nRow][nCol] != 1) {
                    visited[nRow][nCol] = true;
                    queue.offer(new int[]{nRow, nCol});
                }
            }
        }
    }

    public static int meltCheese() {
        List<int[]> meltSpot = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (!visited[i][j] && grid[i][j] == 1) {
                    for (int k = 0; k < 4; k++) {
                        int nRow = i + dRow[k];
                        int nCol = j + dCol[k];
                        if (isValidPos(nRow, nCol) && grid[nRow][nCol] == 2) {
                            meltSpot.add(new int[]{i, j});
                            break;
                        }
                    }
                }
            }
        }

        for (int[] pos : meltSpot) {
            grid[pos[0]][pos[1]] = 0;
        }

        return meltSpot.size();
    }

    public static boolean isValidPos(int row, int col) {
        return 0 <= row && row < N && 0 <= col && col < M;
    }

    public static boolean hasCheese() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
