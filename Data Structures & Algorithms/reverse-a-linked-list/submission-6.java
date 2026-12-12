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
    public ListNode reverseList(ListNode head) {
        if (head == null)
        return null;
        ListNode cur1 = null;
        ListNode cur2 = head;
        ListNode cur3 = head.next;
        while( cur3!= null){
            cur2.next = cur1;
            cur1 = cur2;
            cur2 = cur3;
            cur3 = cur3.next;
             }
                     head = cur2;   
            cur2.next = cur1;
           
            return head;
    }
}
