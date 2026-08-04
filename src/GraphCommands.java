/**
 * Command handler for Graph data structure operations (GCREATE, GADDNODE, GADDEDGE, GCONNECTED).
 */
public class GraphCommands {
    private DataStore dataStore;

    public GraphCommands(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public void gcreate(String graphName) {
        Object existing = dataStore.getRaw(graphName);
        if (existing != null) {
            System.out.println("ERR graph already exists");
            return;
        }
        CustomGraph graph = new CustomGraph();
        dataStore.set(graphName, graph);
    }

    public void gaddnode(String graphName, String nodeName) {
        Object rawGraph = dataStore.getRaw(graphName);
        if (rawGraph == null || !(rawGraph instanceof CustomGraph)) {
            System.out.println("ERR graph does not exist");
            return;
        }

        CustomGraph graph = (CustomGraph) rawGraph;
        boolean success = graph.addVertex(nodeName);
        if (!success) {
            System.out.println("ERR node already exists");
        }
    }
    public void gaddedge(String graphName, String source, String destination, String weightStr) {
        Object rawGraph = dataStore.getRaw(graphName);
        if (rawGraph == null || !(rawGraph instanceof CustomGraph)) {
            System.out.println("ERR graph does not exist");
            return;
        }

        int weight;
        try {
            weight = Integer.parseInt(weightStr);
        } catch (NumberFormatException e) {
            System.out.println("ERR invalid weight format");
            return;
        }

        CustomGraph graph = (CustomGraph) rawGraph;
        boolean success = graph.addEdge(source, destination, weight);
        if (!success) {
            System.out.println("ERR source or destination node does not exist");
        }
    }

    public void gconnected(String graphName, String source, String destination) {
        Object rawGraph = dataStore.getRaw(graphName);
        if (rawGraph == null || !(rawGraph instanceof CustomGraph)) {
            System.out.println("ERR graph does not exist");
            return;
        }

        CustomGraph graph = (CustomGraph) rawGraph;
        if (!graph.getRegisteredVertices().containsKey(source) || !graph.getRegisteredVertices().containsKey(destination)) {
            System.out.println("ERR source or destination node does not exist");
            return;
        }

        if (graph.isConnected(source, destination)) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }
    }

}
