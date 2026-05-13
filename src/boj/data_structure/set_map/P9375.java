package boj.data_structure.set_map;

import java.io.*;
import java.util.*;

public class P9375 {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        for (int t = 0; t < T; t++) {
            int N = Integer.parseInt(br.readLine());
            HashMap<String, Set<String>> hashMap = new HashMap<>();

            for (int i = 0; i < N; i++) {
                String[] inputs = br.readLine().split(" ");
                Set<String> set = hashMap.getOrDefault(inputs[1], new HashSet<>());
                set.add(inputs[0]);
                hashMap.put(inputs[1], set);
            }

            int count = 1;
            for (Map.Entry<String, Set<String>> entry : hashMap.entrySet()) {
                count *= entry.getValue().size() + 1;
            }
            System.out.println(count - 1);
        }
    }
}
