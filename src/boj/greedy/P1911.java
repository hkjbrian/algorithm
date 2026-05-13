package boj.greedy;

import java.io.*;
import java.util.*;


public class P1911 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());

        int[][] arr = new int[N][2];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr, (o1,o2) ->{
            return o1[0] - o2[0];
        });

        int last = - 1;
        int count = 0 ;
        for (int[] pos : arr) {
            int s = pos[0];
            int e = pos[1];

            // 웅덩이 덮기
            while (last < e) {
                if (last <= s) { // 새로운 널빤지로 시작해야 할 때
                    last = s + L;
                }else{           // 이미 웅덩이의 일부를 널빤지가 가리고 있을 때
                    last += L;
                }
                count ++;
            }
        }

        System.out.println(count);
    }

}
