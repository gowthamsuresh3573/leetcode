class Solution {
    public int getDecimalValue(ListNode head) {
        ListNode current = head;
        int total = 0;
        while(current != null){
            total = (total * 2) + current.val;
            current = current.next;
            
        }
        return total;

    }
}
