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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode sortedList = new ListNode();
      
        ListNode curr = sortedList;
        ListNode list1Curr = list1;
        ListNode list2Curr = list2;
    
        while(list1Curr != null && list2Curr != null ){
            if(list1Curr.val <= list2Curr.val){
                curr.next = new ListNode(list1Curr.val);
                list1Curr = list1Curr.next;
            }else{
                curr.next = new ListNode(list2Curr.val);
                list2Curr = list2Curr.next;
            }
            curr = curr.next;
        }
        if(list1Curr != null){
            curr.next = list1Curr;
        }else{
            curr.next = list2Curr;
        }

        return sortedList.next;
    }
}