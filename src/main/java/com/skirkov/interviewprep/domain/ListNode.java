package com.skirkov.interviewprep.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
