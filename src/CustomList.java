/**
 * Custom Doubly Linked List implementation for Redis-like List operations.
 */
public class CustomList {
    ListNode head;
    ListNode tail;
    int size;

    public CustomList() {
        this.size = 0;
    }

    public int addFirst(String value) {
        ListNode newNode = new ListNode(value);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
        return size;
    }

    public int addLast(String value) {
        ListNode newNode = new ListNode(value);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        return size;
    }

    public String removeFirst() {
        if (head == null) {
            return null;
        }
        String val = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        size--;
        return val;
    }

    public String removeLast() {
        if (tail == null) {
            return null;
        }
        String val = tail.value;
        tail = tail.prev;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
        size--;
        return val;
    }

    public String getRange(int start, int end) {
        if (size == 0 || start > end || start >= size) {
            return "";
        }
        if (start < 0) {
            start = 0;
        }
        if (end >= size) {
            end = size - 1;
        }

        StringBuilder sb = new StringBuilder();
        ListNode current = head;
        int index = 0;
        while (current != null && index <= end) {
            if (index >= start) {
                sb.append(current.value).append(" ");
            }
            current = current.next;
            index++;
        }
        return sb.toString().trim();
    }
}
