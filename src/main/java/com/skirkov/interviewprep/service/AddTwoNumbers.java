package com.skirkov.interviewprep.service;

import com.skirkov.interviewprep.domain.ListNode;
import org.springframework.stereotype.Service;

import java.math.BigInteger;

@Service
public class AddTwoNumbers {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        BigInteger num1 = getNumber(l1);
        BigInteger num2 = getNumber(l2);
        BigInteger sum = num1.add(num2);
        return convertToListNode(sum);
    }

    private BigInteger getNumber(ListNode node) {
        StringBuilder numStr = new StringBuilder();
        while (node.next != null) {
            numStr.append(node.val);
            node = node.next;
        }
        numStr.append(node.val);
        return new BigInteger(numStr.reverse().toString());
    }

    private ListNode convertToListNode(BigInteger num) {
        StringBuilder reversedNumStr = new StringBuilder(num + "").reverse();
        return prepareListNode(null, reversedNumStr);
    }

    private ListNode prepareListNode(ListNode listNode, StringBuilder str) {
        if (!str.isEmpty()) {
            ListNode newListNode = null;
            if (listNode == null) {
                newListNode = new ListNode(Integer.parseInt(str.charAt(str.length() - 1) + ""));
            } else {
                newListNode = new ListNode(Integer.parseInt(str.charAt(str.length() - 1) + ""), listNode);
            }
            return prepareListNode(newListNode, str.deleteCharAt(str.length() - 1));
        }
        return listNode;
    }

//    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
//        ListNode dummy = new ListNode(0); // dummy head
//        ListNode temp = dummy; // pointer to build the result
//        int carry = 0;
//
//        while (l1 != null || l2 != null || carry != 0) {
//            int sum = carry; // start with carry
//
//            if (l1 != null) {
//                sum += l1.val;
//                l1 = l1.next;
//            }
//            if (l2 != null) {
//                sum += l2.val;
//                l2 = l2.next;
//            }
//
//            carry = sum / 10; // new carry
//            int digit = sum % 10; // current digit
//
//            temp.next = new ListNode(digit);
//            temp = temp.next;
//        }
//
//        return dummy.next; // skip dummy node
//    }
}
