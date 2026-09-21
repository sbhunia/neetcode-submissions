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

/*

1-> 2-> 3-> 4-> 5-> 6-> 

prev, current 

set prev =null




*/

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null || head.next==null)
            return head;

        int i =1, j =1;

        ListNode prev = null, cur =head, leftTail=null, next = cur.next;
        ListNode midLeft = null;

        while(j<=right){
            if(i<left)
                leftTail = cur; // upgrade the lefttail to left
            else if(i==left)
                midLeft = cur;
            else
                cur.next=prev;
            prev=cur;
            cur=next;
            if(next!=null)
                next=next.next;
            i++;
            j++;
        }
        if(leftTail ==null) // making the head point to
            head = prev;
        else
            leftTail.next = prev;
        midLeft.next = cur;
        return head;
    }
}