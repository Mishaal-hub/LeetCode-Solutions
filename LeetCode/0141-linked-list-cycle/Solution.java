/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
     HashSet<ListNode> set=new HashSet<>();
     //ListNode t=head;
     while(head!=null){
        if(!set.add(head)){
            return true;
        }
        //set.add(head);
        head=head.next;
     }
     return false;
    }
}