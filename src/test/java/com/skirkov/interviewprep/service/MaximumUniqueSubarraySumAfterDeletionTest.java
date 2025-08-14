package com.skirkov.interviewprep.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {MaximumUniqueSubarraySumAfterDeletion.class})
class MaximumUniqueSubarraySumAfterDeletionTest {

    @Autowired
    private MaximumUniqueSubarraySumAfterDeletion maximumUniqueSubarraySumAfterDeletion;

    @Test
    void maxSumCase1() {
        int[] nums = {1, 2, 3, 4, 5};
        int expected = 15;
        int actual = maximumUniqueSubarraySumAfterDeletion.maxSum(nums);
        assertEquals(expected, actual);
    }

    @Test
    void maxSumCase2() {
        int[] nums = {1, 1, 0, 1, 1};
        int expected = 1;
        int actual = maximumUniqueSubarraySumAfterDeletion.maxSum(nums);
        assertEquals(expected, actual);
    }

    @Test
    void maxSumCase3() {
        int[] nums = {1, 2, -1, -2, 1, 0, -1};
        int expected = 3;
        int actual = maximumUniqueSubarraySumAfterDeletion.maxSum(nums);
        assertEquals(expected, actual);
    }

    @Test
    void maxSumCase4() {
        int[] nums = {-1, -2, -1, 0, -5};
        int expected = 0;
        int actual = maximumUniqueSubarraySumAfterDeletion.maxSum(nums);
        assertEquals(expected, actual);
    }
}