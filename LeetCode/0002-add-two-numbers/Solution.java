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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
       ListNode d=new ListNode();
       ListNode temp=d;
       int c=0;
       while(l1!=null||l2!=null||c!=0){
        int s=c;
        if(l1!=null){
            s=s+l1.val;
            l1=l1.next;
        }
        if(l2!=null){
            s=s+l2.val;
            l2=l2.next;
        }
        c=s/10;
        int digit=s%10;
        temp.next=new ListNode(digit);
        temp=temp.next;
       }
       return d.next;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna