import java.util.*;

public class Graph {
    private Map<Integer, List<Integer>> adjacencyList;
    private List<Edge> edges;
    private boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
        this.adjacencyList = new TreeMap<>();
        this.edges = new ArrayList<>();
    }

    public void addVertex(Vertex vertex) {
        adjacencyList.putIfAbsent(vertex.getId(), new ArrayList<>());
    }

    public void addEdge(int from, int to) {
        adjacencyList.putIfAbsent(from, new ArrayList<>());
        adjacencyList.putIfAbsent(to, new ArrayList<>());

        adjacencyList.get(from).add(to);
        edges.add(new Edge(new Vertex(from), new Vertex(to)));

        if (!directed) {
            adjacencyList.get(to).add(from);
            edges.add(new Edge(new Vertex(to), new Vertex(from)));
        }
    }

    public void printGraph() {
        System.out.println("Adjacency List Representation:");

        for (int vertex : adjacencyList.keySet()) {
            System.out.println(vertex + " -> " + adjacencyList.get(vertex));
        }
    }

    public void printEdges() {
        System.out.println("Edges:");

        for (Edge edge : edges) {
            System.out.println(edge);
        }
    }

    public List<Integer> bfs(int start) {
        List<Integer> traversalOrder = new ArrayList<>();

        if (!adjacencyList.containsKey(start)) {
            System.out.println("Start vertex does not exist: " + start);
            return traversalOrder;
        }

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            traversalOrder.add(current);

            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return traversalOrder;
    }

    public List<Integer> dfs(int start) {
        List<Integer> traversalOrder = new ArrayList<>();

        if (!adjacencyList.containsKey(start)) {
            System.out.println("Start vertex does not exist: " + start);
            return traversalOrder;
        }

        Set<Integer> visited = new HashSet<>();
        dfsRecursive(start, visited, traversalOrder);

        return traversalOrder;
    }

    private void dfsRecursive(int current, Set<Integer> visited, List<Integer> traversalOrder) {
        visited.add(current);
        traversalOrder.add(current);

        for (int neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, traversalOrder);
            }
        }
    }

    public int getVertexCount() {
        return adjacencyList.size();
    }

    public int getEdgeCount() {
        if (directed) {
            return edges.size();
        }

        return edges.size() / 2;
    }

    public boolean isDirected() {
        return directed;
    }
}