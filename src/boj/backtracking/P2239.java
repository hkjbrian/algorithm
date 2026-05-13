package boj.backtracking;

import java.io.*;
import java.util.*;

public class P2239 {

    static int[][] arr = new int[9][9];
    static boolean[][] rowUsedNumbers = new boolean[9][10];
    static boolean[][] colUsedNumbers = new boolean[9][10];
    static boolean[][] areaUsedNumbers = new boolean[9][10];
    static List<Integer> defaultNumber = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
    static ArrayList<int[]> blanks;
    static String answer = "999999999999999999999999999999999999999999999999999999999999999999999999999999999";

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        blanks = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            String[] inputs = br.readLine().split("");
            for (int j = 0; j < 9; j++) {
                int num = Integer.parseInt(inputs[j]);

                if (num == 0) {
                    blanks.add(new int[]{i, j});
                } else {
                    rowUsedNumbers[i][num] = true;
                    colUsedNumbers[j][num] = true;
                    areaUsedNumbers[getAreaNum(i,j)][num] = true;
                }
                arr[i][j] = num;
            }
        }
        try {
            DFS(0);
        } catch (RuntimeException e) {
        }
    }

    public static void DFS(int depth) {
        if (depth == blanks.size()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++)
                    sb.append(arr[i][j]);
                sb.append('\n');
            }
            System.out.print(sb);
            throw new RuntimeException();
        }

        int[] pos = blanks.get(depth);
        int row = pos[0];
        int col = pos[1];

        for (int num = 1; num <= 9; num++) {
            if (!available(row, col, num)) continue;

            rowUsedNumbers[row][num] = true;
            colUsedNumbers[col][num] = true;
            areaUsedNumbers[getAreaNum(row,col)][num] = true;
            arr[row][col] = num;
            DFS(depth + 1);
            rowUsedNumbers[row][num] = false;
            colUsedNumbers[col][num] = false;
            areaUsedNumbers[getAreaNum(row,col)][num] = false;
            arr[row][col] = 0;
        }
    }

    public static int getAreaNum(int i, int j) {
        if (0 <= i && i < 3) {
            if (0 <= j && j < 3) return 0;
            if (3 <= j && j < 6) return 1;
            if (6 <= j && j < 9) return 2;
        }
        if (3 <= i && i < 6) {
            if (0 <= j && j < 3) return 3;
            if (3 <= j && j < 6) return 4;
            if (6 <= j && j < 9) return 5;
        }
        if (6 <= i && i < 9) {
            if (0 <= j && j < 3) return 6;
            if (3 <= j && j < 6) return 7;
            if (6 <= j && j < 9) return 8;
        }

        return -1;
    }

    public static boolean available(int row, int col, int num) {
        return !rowUsedNumbers[row][num] && !colUsedNumbers[col][num] && !areaUsedNumbers[getAreaNum(row, col)][num];
    }
}
