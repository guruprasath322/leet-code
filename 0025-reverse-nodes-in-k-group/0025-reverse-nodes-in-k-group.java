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
        if(head==null ) return head;
        if(k==1) return head;

        //define curr and prev
        ListNode dummy=head;
        for(int i=0;i<k;i++){
            if(dummy==null) return head;
            dummy=dummy.next;
        }
        ListNode newHead=reverse(head,dummy);
        head.next=reverseKGroup(dummy,k);
        return newHead;

    }
    public ListNode reverse(ListNode cur,ListNode end){
        ListNode prev=null;
        while(cur!=end){
            ListNode nextNode=cur.next;
            cur.next=prev;
            prev=cur;
            cur=nextNode;
        }
        return prev;
    }
}