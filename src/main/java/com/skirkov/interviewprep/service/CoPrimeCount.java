package com.skirkov.interviewprep.service;

import org.springframework.stereotype.Service;

@Service
public class CoPrimeCount {

    public int[] countCoPrimes(int[] arrA) {
        int n = arrA.length;
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = phi(arrA[i]);
        }
        return result;
    }

    // Euler's Totient Function
    private int phi(int num) {
        int result = num;
        int p = 2;

        while (p * p <= num) {
            if (num % p == 0) {
                while (num % p == 0) {
                    num /= p;
                }
                result -= result / p; // Apply φ(n) formula
            }
            p++;
        }
        // If num > 1, it's a prime factor > sqrt(original num)
        if (num > 1) {
            result -= result / num;
        }
        return result;
    }
}
