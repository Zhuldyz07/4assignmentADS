import java.util.List;

public class Experiment {

    public void runTraversals(Graph graph, int startVertex, String graphName, boolean printTraversal) {
        System.out.println("\n=== " + graphName + " ===");
        System.out.println("Vertices: " + graph.getVertexCount());
        System.out.println("Edges: " + graph.getEdgeCount());

        long startBFS = System.nanoTime();
        List<Integer> bfsResult = graph.bfs(startVertex);
        long endBFS = System.nanoTime();

        long startDFS = System.nanoTime();
        List<Integer> dfsResult = graph.dfs(startVertex);
        long endDFS = System.nanoTime();

        long bfsTime = endBFS - startBFS;
        long dfsTime = endDFS - startDFS;

        if (printTraversal) {
            System.out.println("BFS Traversal Order: " + bfsResult);
            System.out.println("DFS Traversal Order: " + dfsResult);
        }

        System.out.println("BFS Time: " + bfsTime + " ns");
        System.out.println("DFS Time: " + dfsTime + " ns");

        if (bfsTime < dfsTime) {
            System.out.println("Result: BFS was faster in this experiment.");
        } else if (dfsTime < bfsTime) {
            System.out.println("Result: DFS was faster in this experiment.");
        } else {
            System.out.println("Result: BFS and DFS had the same execution time.");
        }
    }

    public void runMultipleTests() {
        Graph smallGraph = Main.createGraph(10);
        Graph mediumGraph = Main.createGraph(30);
        Graph largeGraph = Main.createGraph(100);

        System.out.println("========== GRAPH TRAVERSAL EXPERIMENT ==========");

        System.out.println("\n--- Small Graph Structure ---");
        smallGraph.printGraph();

        runTraversals(smallGraph, 0, "Small Graph - 10 Vertices", true);
        runTraversals(mediumGraph, 0, "Medium Graph - 30 Vertices", true);
        runTraversals(largeGraph, 0, "Large Graph - 100 Vertices", true);
    }

    public void printResults() {
        System.out.println("\n========== FINAL ANALYSIS ==========");
        System.out.println("Both BFS and DFS have time complexity O(V + E).");
        System.out.println("V represents the number of vertices.");
        System.out.println("E represents the number of edges.");
        System.out.println("BFS uses a queue and explores the graph level by level.");
        System.out.println("DFS uses recursion and explores as deep as possible before backtracking.");
        System.out.println("Execution time usually increases when the number of vertices and edges increases.");
        System.out.println("Traversal experiments completed.");
    }
}