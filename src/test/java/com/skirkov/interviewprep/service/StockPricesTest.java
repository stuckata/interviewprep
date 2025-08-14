package com.skirkov.interviewprep.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {StockPrices.class})
class StockPricesTest {

    @Autowired
    private StockPrices stockPrices;

    @Test
    void stockPricesTest1() {
        List<Integer> arr = List.of(3, 3, 4, 7, 8);
        int d = 5;
        int expected = 3;

        int result = this.stockPrices.getTripletCount(arr, d);
        assertEquals(expected, result);
    }

    @Test
    void stockPricesTest2() {
        List<Integer> arr = List.of(3, 3, 4, 7, 8);
        int d = 5;
        int expected = 3;

        int result = this.stockPrices.getTripletCountOptimizedSolution(arr, d);
        assertEquals(expected, result);
    }
}