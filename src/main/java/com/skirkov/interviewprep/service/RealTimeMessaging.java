package com.skirkov.interviewprep.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RealTimeMessaging {

    public int getMinimumTime(List<Integer> platformTime, List<Integer> supportTime) {
        int n = platformTime.size();
        int low = 0;
        int high = 0;

        // Upper bound: all messages on platform
        for (int t : platformTime) high += t;
        // Or worst support time
        for (int t : supportTime) high = Math.max(high, t);

        // Binary search over possible total times
        while (low < high) {
            int mid = (low + high) / 2;
            if (canDeliverInTime(platformTime, supportTime, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    private boolean canDeliverInTime(List<Integer> platformTime, List<Integer> supportTime, int limit) {
        int totalPlatform = 0;
        int maxSupport = 0;

        // Greedy: put message on platform if it can't fit in support within limit
        for (int i = 0; i < platformTime.size(); i++) {
            if (supportTime.get(i) > limit) {
                // Must go to platform
                totalPlatform += platformTime.get(i);
                if (totalPlatform > limit) return false;
            } else {
                maxSupport = Math.max(maxSupport, supportTime.get(i));
            }
        }

        // If max support already exceeds limit, we must move some from support to platform
        if (maxSupport > limit) return false;

        // If platform sum exceeds limit, fail
        return totalPlatform <= limit;
    }
}
