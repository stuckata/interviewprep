package com.skirkov.interviewprep.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {RealTimeMessaging.class})
class RealTimeMessagingTest {

    @Autowired
    private RealTimeMessaging realTimeMessaging;

    @Test
    void getMinimumTimeTest1() {
        int n = 6;
        List<Integer> platformTime = List.of(9, 6, 8, 6, 4, 4);
        List<Integer> supportTime = List.of(4, 3, 7, 7, 9, 8);
        int expected = 8;

        int result = realTimeMessaging.getMinimumTime(platformTime, supportTime);
        assertEquals(expected, result);
    }
}