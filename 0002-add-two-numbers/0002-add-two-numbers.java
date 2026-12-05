/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode ANS = new ListNode();
        ListNode StoredHead = ANS;
        int carry = 0;
        while (l1 != null && l2 != null) {
            int temp = l1.val + l2.val + carry;
            int unit = temp % 10;
            ANS.val = unit ;
            temp = temp / 10;
            carry = temp % 10;
            ANS.next = new ListNode();
            ANS = ANS.next;
            l1 = l1.next;
            l2 = l2.next;
            System.out.println(carry);
        }
        while (l1 != null) {
            int temp = l1.val + carry;
            int unit = temp % 10;
            System.out.println(unit);
            ANS.val = unit;
            temp = temp / 10;
            carry = temp % 10;
            ANS.next = new ListNode();
            ANS = ANS.next;
            l1 = l1.next;
        }
        while (l2 != null) {
            int temp = l2.val + carry;
            int unit = temp % 10;
            ANS.val = unit;
            temp = temp / 10;
            carry = temp % 10;
            ANS.next = new ListNode();
            ANS = ANS.next;
            l2 = l2.next;
        }
        if (carry != 0) {
            ANS.val = carry;
            return StoredHead;
        }
        ANS = StoredHead;

        while (ANS.next.next != null) {
            ANS = ANS.next;
        }

        ANS.next = null;
        return StoredHead;
    }
}