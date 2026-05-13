package boj;

import java.io.*;
import java.util.*;

public class P15702 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int[] score = new int[N];
        int M = Integer.parseInt(st.nextToken());
        HashMap<Integer, Integer> studentScoreMap = new HashMap<>();

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            score[i] = Integer.parseInt(st.nextToken());
        }

        int maxScore = -1;
        int maxIndex = -1;

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int studentId = Integer.parseInt(st.nextToken());
            int total = 0;
            for (int j = 0; j < N; j++) {
                if (st.nextToken().equals("O")) {
                    total += score[j];
                }
            }
            // 점수가 더 크거나, 동점이면 더 작은 ID 선택
            if (total > maxScore || (total == maxScore && studentId < maxIndex)) {
                maxScore = total;
                maxIndex = studentId;
            }
        }

        System.out.println(maxIndex + " " + maxScore);
    }

}
