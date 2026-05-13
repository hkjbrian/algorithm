package boj.greedy;

import java.io.*;
import java.util.*;

public class P25943 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int[] arr = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int right = arr[0];
        int left = arr[1];

        for (int i = 2; i < N; i++) {
            if ( left <= right ) left += arr[i];
            else right += arr[i];
        }

        int[] weight = {100, 50, 20, 10, 5, 2, 1};
        int index = 0 ;
        int answer = 0 ;

        if ( left != right ){
            int diff = Math.abs(left - right);

            while ( diff > 0 ){
                if ( diff / weight[index] > 0 ){
                    answer += diff / weight[index];
                    diff %= weight[index];
                }
                index ++;
            }
        }

        System.out.println(answer);
    }

}
