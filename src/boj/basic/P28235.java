package boj.basic;

import java.io.*;

public class P28235 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String input = br.readLine();

        String result = "";

        if (input.startsWith("S")) result = "HIGHSCHOOL";
        if (input.startsWith("C")) result = "MASTER";
        if (input.startsWith("2")) result = "0611";
        if (input.startsWith("A")) result = "CONTEST";

        System.out.println(result);
    }

}
