package amazongoogle;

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
    public ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        //When fast reaches the end of the list (or can’t move further), slow will be at the middle.
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        return slow;
    }
}
/*
Because fast moves twice as fast, it reaches the end in half the steps.
So, when fast has moved n steps, slow has only moved n/2 steps.
Therefore, slow ends up at the middle of the list.
*/
/*
Concept Explanation
fast != null && fast.next != null   Ensures we don’t go out of bounds
fast = fast.next.next   Makes fast reach end twice as fast
slow    Moves half as fast, ends up in the middle
*/