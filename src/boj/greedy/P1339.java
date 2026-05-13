package boj.greedy;

import java.util.*;
import java.io.*;

public class P1339 {

    static HashMap<String, Integer> hashMap, resultMap;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        String[] inputs = new String[N];
        hashMap = new HashMap<>();
        for (int i = 0; i < N; i++) {
            inputs[i] = br.readLine();
            calculate(inputs[i]);
        }

        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(hashMap.entrySet());
        entryList.sort((o1, o2) ->
                o2.getValue() - o1.getValue()
        );

        resultMap = new HashMap<>();

        int num = 9 ;
        for (Map.Entry<String, Integer> entry : entryList) {
            resultMap.put(entry.getKey(), num--);
        }

        int answer = 0 ;
        for (int i = 0; i < N; i++) {
            answer += change(inputs[i]);
        }

        System.out.println(answer);
    }

    public static void calculate(String input) {

        int length = input.length();
        int score = (int) Math.pow(10, length - 1);

        for (int i = 0; i < length; i++) {
            String key = input.substring(i, i + 1);
            int s = hashMap.getOrDefault(key, 0) + score;
            hashMap.put(key, s);
            score /= 10;
        }
    }

    public static int change(String input) {

        int length = input.length();
        int score = (int) Math.pow(10, length - 1);
        int result = 0 ;

        for (int i = 0; i < length; i++) {
            String key = input.substring(i, i + 1);
            result += score * resultMap.get(key);
            score /= 10;
        }

        return result;
    }
}
