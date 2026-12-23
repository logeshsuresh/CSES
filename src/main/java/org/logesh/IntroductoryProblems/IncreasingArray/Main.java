package org.logesh.IntroductoryProblems.IncreasingArray;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());

        StringTokenizer st = new StringTokenizer(br.readLine());

        long minOps = 0;
        long prev = Long.parseLong(st.nextToken());

        for (int i = 1; i < n; i++) {
            long curr = Long.parseLong(st.nextToken());

            if (curr < prev) {
                minOps += prev - curr;
            } else {
                prev = curr;
            }
        }

        System.out.println(minOps);
    }
}