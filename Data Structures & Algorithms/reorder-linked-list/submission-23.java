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
        //find middle
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast=fast.next.next;
        }
        //reverse second list
        ListNode curr2 = slow.next;
        slow.next= null;
        ListNode prev2 = null;

        while(curr2!=null){
            ListNode temp = curr2.next;
            curr2.next = prev2;
            prev2 = curr2;
            curr2 = temp;
        }

        
        //join one by one from first list with second list
        curr2 = prev2;
        ListNode curr1 = head;
        while(curr2!=null && curr1!=null) {
            ListNode temp1 = curr1.next;
            ListNode temp2 = curr2.next;
            curr1.next = curr2;
            curr2.next = temp1;
            curr1 = temp1;
            curr2 = temp2;
        }


    }
}
