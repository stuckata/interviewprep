package com.skirkov.interviewprep.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {CoPrimeCount.class})
class CoPrimeCountTest {

    @Autowired
    private CoPrimeCount coPrimeCount;

    @Test
    void coPrimeCountTest1() {
        int[] arrA = {5, 8, 14};
        int[] expected = {4, 4, 6};

        int[] result = this.coPrimeCount.countCoPrimes(arrA);
        assertArrayEquals(expected, result);
    }
}