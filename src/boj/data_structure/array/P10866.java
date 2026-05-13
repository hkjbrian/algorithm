package boj.data_structure.array;

import java.io.*;
import java.util.*;

public class P10866 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        LinkedList<Integer> arrayList = new LinkedList<>();

        for (int i = 0; i < N; i++) {
            String input = br.readLine();
            String[] orders = input.split(" ");

            if (orders[0].equals("push_front")) {
                arrayList.addFirst(Integer.parseInt(orders[1]));
            }

            if (orders[0].equals("push_back")) {
                arrayList.addLast(Integer.parseInt(orders[1]));
            }

            if (orders[0].equals("pop_front")) {
                int element = -1;
                if (!arrayList.isEmpty()) {
                    element = arrayList.removeFirst();
                }
                System.out.println(element);
            }

            if (orders[0].equals("pop_back")) {
                int element = -1;
                if (!arrayList.isEmpty()) {
                    element = arrayList.removeLast();
                }
                System.out.println(element);
            }

            if (orders[0].equals("size")) {
                System.out.println(arrayList.size());
            }

            if (orders[0].equals("empty")) {
                System.out.println(arrayList.isEmpty() ? 1 : 0 );
            }

            if (orders[0].equals("front")) {
                int element = -1;
                if (!arrayList.isEmpty()) {
                    element = arrayList.peekFirst();
                }
                System.out.println(element);
            }

            if (orders[0].equals("back")) {
                int element = -1;
                if (!arrayList.isEmpty()) {
                    element = arrayList.peekLast();
                }
                System.out.println(element);
            }
        }
    }
}
