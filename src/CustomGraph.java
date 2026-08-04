/**
 * Custom Adjacency List Graph implementation with custom BFS queue for connectivity checking.
 */
public class CustomGraph {
    public static class EdgeNode {
        public String destination;
        public int weight;
        public EdgeNode next;

        public EdgeNode(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
            this.next = null;
        }
    }

    private static class QueueNode {
        String data;
        QueueNode next;

        QueueNode(String data) {
            this.data = data;
            this.next = null;
        }
    }

    private static class CustomQueue {
        private QueueNode front;
        private QueueNode rear;

        public void enqueue(String val) {
            QueueNode newNode = new QueueNode(val);
            if (rear == null) {
                front = rear = newNode;
                return;
            }
            rear.next = newNode;
            rear = newNode;
        }

        public String dequeue() {
            if (front == null) {
                return null;
            }
            String val = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return val;
        }

        public boolean isEmpty() {
            return front == null;
        }
    }

    private CustomHashMap vertices;
    private CustomHashMap registeredVertices;

    public CustomGraph() {
        this.vertices = new CustomHashMap();
        this.registeredVertices = new CustomHashMap();
    }

    public boolean addVertex(String vertex) {
        if (registeredVertices.containsKey(vertex)) {
            return false;
        }
        registeredVertices.put(vertex, "PRESENT");
        vertices.put(vertex, null);
        return true;
    }

    public boolean addEdge(String source, String destination, int weight) {
        if (!registeredVertices.containsKey(source) || !registeredVertices.containsKey(destination)) {
            return false;
        }
        updateOrInsertEdge(source, destination, weight);
        updateOrInsertEdge(destination, source, weight);
        return true;
    }

    private void updateOrInsertEdge(String u, String v, int weight) {
        EdgeNode head = (EdgeNode) vertices.get(u);
        EdgeNode current = head;
        while (current != null) {
            if (current.destination.equals(v)) {
                current.weight = weight;
                return;
            }
            current = current.next;
        }
        EdgeNode newEdge = new EdgeNode(v, weight);
        newEdge.next = head;
        vertices.put(u, newEdge);
    }

    public boolean isConnected(String source, String destination) {
        if (!registeredVertices.containsKey(source) || !registeredVertices.containsKey(destination)) {
            return false;
        }
        if (source.equals(destination)) {
            return true;
        }

        CustomHashMap visited = new CustomHashMap();
        CustomQueue queue = new CustomQueue();

        queue.enqueue(source);
        visited.put(source, "VISITED");

        while (!queue.isEmpty()) {
            String current = queue.dequeue();
            if (current.equals(destination)) {
                return true;
            }

            EdgeNode edge = (EdgeNode) vertices.get(current);
            while (edge != null) {
                if (!visited.containsKey(edge.destination)) {
                    visited.put(edge.destination, "VISITED");
                    queue.enqueue(edge.destination);
                }
                edge = edge.next;
            }
        }
        return false;
    }

    public CustomHashMap getVertices() {
        return vertices;
    }

    public CustomHashMap getRegisteredVertices() {
        return registeredVertices;
    }
}
