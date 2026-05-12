public class Main {

    public static void main(String[] args) {
        Experiment experiment = new Experiment();

        experiment.runMultipleTests();
        experiment.printResults();
    }

    public static Graph createGraph(int size) {
        Graph graph = new Graph(false);

        for (int i = 0; i < size; i++) {
            graph.addVertex(new Vertex(i));
        }

        if (size == 10) {
            createSmallGraph(graph);
        } else {
            createBinaryTreeLikeGraph(graph, size);
        }

        return graph;
    }

    private static void createSmallGraph(Graph graph) {
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 3);

        graph.addEdge(1, 4);
        graph.addEdge(1, 5);

        graph.addEdge(2, 6);
        graph.addEdge(2, 7);

        graph.addEdge(3, 8);
        graph.addEdge(3, 9);
    }

    private static void createBinaryTreeLikeGraph(Graph graph, int size) {
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            graph.addEdge(parent, i);
        }
    }
}