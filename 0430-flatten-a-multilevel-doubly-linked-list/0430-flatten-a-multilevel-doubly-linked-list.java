class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }

        Node curr = head;

        while (curr != null && curr.child == null) {
            curr = curr.next;
        }

        if (curr == null) {
            return head;
        }

        Node flattenedChild = flatten(curr.child);

        if (flattenedChild != null) {
            flattenedChild.prev = curr;
        }

        Node temp = curr.next;
        curr.next = flattenedChild;
        curr.child = null;

        while (curr.next != null) {
            curr = curr.next;
        }

        curr.next = temp;

        if (temp != null) {
            temp.prev = curr;
        }

        return head;
    }
}