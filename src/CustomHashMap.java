/**
 * Custom hash table implementation supporting collision resolution via chaining.
 * Dynamically resizes when the load factor exceeds 0.75.
 */

class CustomHashMap {
    private Node[] table;
    private int size;
    private int capacity;

    public CustomHashMap() {
        this.capacity = 16;
        this.table = new Node[capacity];
        this.size = 0;
    }

    private int hash(String key) {
        return (key.hashCode() & 0x7fffffff) % capacity;
    }

    public void put(String key, Object value) {
        if ((float) size / capacity >= 0.75f) {
            resize();
        }
        int index = hash(key);
        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = table[index];
        table[index] = newNode;
        size++;
    }

    public Object get(String key) {
        int index = hash(key);
        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public void remove(String key) {
        int index = hash(key);
        Node current = table[index];
        Node prev = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    public boolean containsKey(String key) {
        return get(key) != null;
    }

    private void resize() {
        capacity *= 2;
        Node[] oldTable = table;
        table = new Node[capacity];
        size = 0;
        for (Node head : oldTable) {
            Node current = head;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }
}
