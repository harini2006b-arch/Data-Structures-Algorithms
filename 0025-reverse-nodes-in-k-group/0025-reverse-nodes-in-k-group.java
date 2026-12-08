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
        ListNode temp=head;
        int nc=0;
        while(temp!=null){
            temp=temp.next;
            nc++;
        }
        ListNode prev=null;
        ListNode curr=head;
        while(nc>=k){
            ListNode i=reverse(curr,k);
            if(prev==null){
                head=i;
            }else{
                prev.next=i;
            }
            prev=curr;
            curr=prev.next;
            nc-=k;
        }
        return head;
    }
    public ListNode reverse(ListNode head,int k){
        int c=0;
        ListNode prev=null;
        ListNode curr=head;
        while(c<k){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            c++;
        }
        head.next=curr;
        return prev;
    }
}