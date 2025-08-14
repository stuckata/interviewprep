package com.skirkov.interviewprep.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockPrices {

    public int getTripletCount(List<Integer> arr, int d) {
        int n = arr.size();
        int count = 0;

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    int sum = arr.get(i) + arr.get(j) + arr.get(k);
                    if (sum % d == 0) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public int getTripletCountOptimizedSolution(List<Integer> arr, int d) {
        int n = arr.size();
        int count = 0;

        // Frequency of remainders for indices before the current middle
        int[] remainderFreq = new int[d];

        // Iterate over middle index j
        for (int j = 0; j < n; j++) {
            // For each k > j
            for (int k = j + 1; k < n; k++) {
                int remainderSumJK = (arr.get(j) + arr.get(k)) % d;
                int neededRemainder = (d - remainderSumJK) % d;
                count += remainderFreq[neededRemainder];
            }
            // Add the current element's remainder to the frequency for future triplets
            remainderFreq[arr.get(j) % d]++;
        }

        return count;
    }
}
