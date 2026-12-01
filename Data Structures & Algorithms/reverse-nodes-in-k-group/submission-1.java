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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode groupPrev = dummy;

        while(true){
            // Gets the last node of curr group
            ListNode kth = getKth(groupPrev, k);
            if(kth == null){
                break;
            }
            // Gets the next group first Node
            ListNode groupNext = kth.next; 


            ListNode prev = kth.next;
            ListNode curr = groupPrev.next;
            
            // Keep iterating until groupNext reached
            // Reversing the nodes 
            while (curr != groupNext) {
                ListNode tmp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tmp;
            }
            ListNode tmp = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = tmp; // This changes the node to the last node leaving the ref to dummy;
            System.out.println(groupPrev.val);
        }
        return dummy.next;
    }
   private ListNode getKth(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }

}
