class Solution {
    public int lengthOfLoop(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                int l = 1;
                Node temp = slow.next;

                while (temp != slow) {
                    temp = temp.next;
                    l++;
                }

                return l;
            }
        }

        return 0;
    }
}
 
