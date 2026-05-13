package boj.data_structure.set_map;

import java.io.*;
import java.util.*;

public class P1822 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int nA = Integer.parseInt(st.nextToken());
        int nB = Integer.parseInt(st.nextToken());

        TreeSet<Integer> setA = new TreeSet<>();
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < nA; i++) {
            setA.add(Integer.parseInt(st.nextToken()));
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < nB; i++) {
            setA.remove(Integer.parseInt(st.nextToken()));
        }

        StringBuilder sb = new StringBuilder();
        if (setA.isEmpty()) {
            sb.append("0");
        } else {
            for (Integer num : setA) {
                sb.append(num).append(" ");
            }
            System.out.println(setA.size());
        }
        System.out.println(sb);
    }
}
