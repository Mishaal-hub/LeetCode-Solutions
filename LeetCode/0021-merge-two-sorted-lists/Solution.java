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
        ListNode dummy=new ListNode(0);
        ListNode cur=dummy;
        ListNode l=list1;
        ListNode v=list2;
        while(l!=null&&v!=null){
            if(l.val<v.val){
                cur.next=l;
                l=l.next;
            }
            else{
                cur.next=v;
                v=v.next;
            }
            cur=cur.next;
        }
        if(l!=null){
            cur.next=l;
        }
        else{
            cur.next=v;
        }
        return dummy.next;
    }
}