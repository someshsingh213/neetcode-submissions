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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        //find the middle
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        //reverse second half
        ListNode currSecondHalf = slow;
        ListNode prevSecondHalf = null;
        while(currSecondHalf!=null){
            ListNode temp = currSecondHalf.next;
            currSecondHalf.next = prevSecondHalf;
            prevSecondHalf = currSecondHalf;
            currSecondHalf = temp;
        }

        currSecondHalf = prevSecondHalf;
        ListNode currFirstHalf = head;

        while(currSecondHalf!=null && currFirstHalf!=null){
            ListNode temp1 = currFirstHalf.next;
            currFirstHalf.next = currSecondHalf;
            ListNode temp2 = currSecondHalf.next;
            currSecondHalf.next = temp1;
            currFirstHalf = temp1;
            currSecondHalf = temp2;
        }
    }
}
