package boj.data_structure.set_map;

import java.io.*;
import java.util.*;

public class P1302 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());

        HashMap<String, Integer> hashMap = new HashMap<>();

        for (int i = 0; i < N; i++) {
            String input = br.readLine();
            hashMap.put(input, hashMap.getOrDefault(input, 0) + 1);
        }

        int maxCount = 0;
        String maxKey = "";
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxKey = entry.getKey();
            } else if (entry.getValue() == maxCount) {
                if (maxKey.compareTo(entry.getKey()) > 0) {
                    maxKey = entry.getKey();
                }
            }
        }

        System.out.println(maxKey);
    }
}
