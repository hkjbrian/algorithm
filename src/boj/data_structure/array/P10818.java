package boj.data_structure.array;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;

public class P10818 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        ArrayList<Integer> arrayList = new ArrayList<>();

        String[] inputs = br.readLine().split(" ");
        for (int i = 0; i < N; i++) {
            arrayList.add(Integer.parseInt(inputs[i]));
        }

        Integer max = Collections.max(arrayList);
        Integer min = Collections.min(arrayList);

        System.out.println(min + " " + max);
    }
}
