package boj.data_structure.set_map;

import java.io.*;
import java.util.*;

public class P5052 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for (int t = 0; t < T; t++) {
            String flag = "YES";
            int n = Integer.parseInt(br.readLine());

            List<String> arrayList = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String input = br.readLine();
                arrayList.add(input);
            }

            Collections.sort(arrayList);

            for (int i = 0; i < n - 1; i++) {
                if (arrayList.get(i + 1).startsWith(arrayList.get(i))) {
                    flag = "NO";
                    break;
                }
            }
            System.out.println(flag);
        }
    }
}
