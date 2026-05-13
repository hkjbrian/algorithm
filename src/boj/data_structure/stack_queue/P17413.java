package boj.data_structure.stack_queue;

import java.io.*;
import java.util.*;

public class P17413 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] inputs = br.readLine().split("");
        Deque<String> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        int index = 0;
        while (index < inputs.length) {
            String ch = inputs[index++];

            if (ch.equals("<")) {
                while (!stack.isEmpty()) {
                    sb.append(stack.pop());
                }
                sb.append(ch);
                while (true) {
                    String c = inputs[index++];
                    sb.append(c);
                    if (c.equals(">")) break;
                }
            } else if (ch.equals(" ")) {
                while (!stack.isEmpty()) {
                    sb.append(stack.pop());
                }
                sb.append(" ");
            } else {
                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        System.out.println(sb);
    }
}
