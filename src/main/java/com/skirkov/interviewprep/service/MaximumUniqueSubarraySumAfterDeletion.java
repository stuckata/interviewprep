package com.skirkov.interviewprep.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MaximumUniqueSubarraySumAfterDeletion {

    public int maxSum(int[] nums) {
        int max = Arrays.stream(nums).max().orElse(Integer.MAX_VALUE);
        if (max <= 0) {
            return max;
        }

        Set<Integer> seen = new HashSet<>();
        int sum = 0;
        for (int n : nums) {
            if (n > 0 && seen.add(n)) {
                sum += n;
            }
        }
        return sum;
    }
}
