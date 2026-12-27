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
    public ListNode oddEvenList(ListNode head) {
        
        ListNode oddTemp = head;
        ListNode evenTemp = head.next;
        ListNode even = evenTemp;
        while( oddTemp.next != null && oddTemp != null)
        {
            oddTemp.next = oddTemp.next.next;
            oddTemp = oddTemp.next;
            if( evenTemp.next != null && evenTemp.next.next != null )
            {
                evenTemp.next = evenTemp.next.next;
                evenTemp = evenTemp.next;
            }
        }
        evenTemp.next = null;
        oddTemp.next = even;
        return head;
    }
}