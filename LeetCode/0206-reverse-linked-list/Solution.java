
class Solution {
    public ListNode reverseList(ListNode head) {
       ListNode cur=head;
       ListNode prev=null;
       while(cur!=null){
        ListNode t=cur.next;
        cur.next=prev;
        prev=cur;
        cur=t;
       }
       return prev;
    }
}