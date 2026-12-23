package org.logesh.IntroductoryProblems.Repititions;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        int n = s.length();
        int left = 0, right = 0;
        int maxLength = 1;
        while (right < n) {
            char charAtRight = s.charAt(right);
            while (s.charAt(left) != charAtRight && left < right) {
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }
        System.out.println(maxLength);
        scanner.close();
    }

}
