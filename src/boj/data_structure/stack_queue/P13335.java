package boj.data_structure.stack_queue;

import java.io.*;
import java.util.*;

public class P13335 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());

        int[] trucks = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            trucks[i] = Integer.parseInt(st.nextToken());
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < w; i++) {
            queue.offer(0);
        }

        int currentL = 0; // 현재 다리에 올라가 있는 하중
        int count = 0;
        int index = 0 ;

        while (index < n) {
            currentL -= queue.poll();

            if (trucks[index] + currentL <= L) {
                currentL += trucks[index];
                queue.offer(trucks[index]);
                index ++;
            }else {
                queue.offer(0);
            }
            count ++;
        }

        System.out.println(count + w);
    }
}
