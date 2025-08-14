package com.skirkov.interviewprep.service;

import com.skirkov.interviewprep.domain.ListNode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {AddTwoNumbers.class})
class AddTwoNumbersTest {

    @Autowired
    private AddTwoNumbers addTwoNumbers;

    @Test
    void addTwoNumbersTest1() {
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
        ListNode expected = new ListNode(7, new ListNode(0, new ListNode(8)));

        ListNode result = this.addTwoNumbers.addTwoNumbers(l1, l2);
        assertThat(result).usingRecursiveComparison().isEqualTo(expected);
    }

    @Test
    void addTwoNumbersTest2() {
        ListNode l1 = new ListNode(0);
        ListNode l2 = new ListNode(0);
        ListNode expected = new ListNode(0);

        ListNode result = this.addTwoNumbers.addTwoNumbers(l1, l2);
        assertThat(result).usingRecursiveComparison().isEqualTo(expected);
    }

    @Test
    void addTwoNumbersTest3() {
        ListNode l1 = new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9)))))));
        ListNode l2 = new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9))));
        ListNode expected = new ListNode(8, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(0, new ListNode(0, new ListNode(0, new ListNode(1))))))));

        ListNode result = this.addTwoNumbers.addTwoNumbers(l1, l2);
        assertThat(result).usingRecursiveComparison().isEqualTo(expected);
    }
}