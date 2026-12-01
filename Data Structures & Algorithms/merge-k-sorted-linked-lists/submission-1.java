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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length == 0) return null;

    //    PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
    //     for(ListNode listNode : lists){
    //         if(listNode != null){
    //             minHeap.offer(listNode);
    //         }
    //     }
    //     ListNode dummy = new ListNode(0);
    //     ListNode curr = dummy;
    //     while(!minHeap.isEmpty()){
    //         ListNode node = minHeap.poll();
    //         curr.next = node;
    //         curr = curr.next;

    //         node = node.next;
    //         if(node != null){
    //             minHeap.offer(node);
    //         }
    //     }
    //     return dummy.next;


        // Keep running until only 1 list remains
        while(lists.length > 1){
            // Create a list to keep the merge list 
            List<ListNode> mergedLists = new ArrayList<>();
            for(int i = 0;i < lists.length; i+=2){
                //Merge adjancent List
                ListNode l1 = lists[i];
                ListNode l2 = i + 1 < lists.length ? lists[i+1] : null;
                mergedLists.add(mergeLists(l1,l2));
            }
            // Covert the List into an array 
            lists = mergedLists.toArray(new ListNode[0]);
        }   
        return lists[0];
    }
    private ListNode mergeLists(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while(l1 != null && l2 != null){
            if(l1.val < l2.val){
                curr.next = l1;
                l1 = l1.next;
            }else{
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        if(l1!=null){
            curr.next = l1;
        }
        if(l2 != null){
            curr.next = l2;
        }
        
        return dummy.next;
    }
}
