package com.auth;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class TwoPointers {
    private static int removeDuplicatesInPlace(int[] a) {
        if (a.length == 0) return 0;
        int k = 1;
        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[k - 1]) {
                a[k++] = a[i];
            }
        }
        return k;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) {
            System.err.println("Ожидается строка с массивом.");
            return;
        }

        int[] a = Arrays.stream(line.trim().split("[,\\s]+"))
                .filter(s -> !s.isEmpty())
                .mapToInt(Integer::parseInt)
                .toArray();

        int k = removeDuplicatesInPlace(a);
        System.out.print("[");
        for (int i = 0; i < k; i++) {
            System.out.print(a[i]);
            if (i + 1 < k) System.out.print(", ");
        }
        System.out.println("]");
    }
}