# Assignment 4: Graph Traversal and Representation System

**Student:** Zhuldyz Smagul  
**Group:** BDA-2506

---

## A. Project Overview
This project focuses on the implementation and analysis of fundamental graph data structures and traversal algorithms.
* **Graph Structure**: The project implements a graph system capable of representing vertices and edges in various configurations.
* **Vertices and Edges**: Vertices represent the nodes of the graph, while edges represent the connections between these nodes.
* **Overview of BFS and DFS**:
    * **Breadth-First Search (BFS)**: A traversal algorithm that explores a graph level by level, starting from a source node and visiting all its neighbors before moving to the next level.
    * **Depth-First Search (DFS)**: A traversal algorithm that explores as far as possible along each branch before backtracking.

## B. Class Descriptions
The system is built using a structured Object-Oriented approach:
* **Vertex**: Represents a node in the graph with a unique identifier (`id`).
* **Edge**: Represents a connection between a `source` vertex and a `destination` vertex.
* **Graph**: The central class managing the graph structure. It uses an **Adjacency List** representation to store vertices and their connections efficiently.
* **Adjacency List**: This representation uses a collection of lists where each list describes the set of neighbors of a vertex, providing an efficient way to traverse edges.

## C. Algorithm Descriptions

### Breadth-First Search (BFS)
* **Step-by-step explanation**:
    1. Initialize a queue and a "visited" set.
    2. Mark the starting node as visited and enqueue it.
    3. While the queue is not empty:
       - Dequeue a vertex.
       - For each unvisited neighbor, mark it as visited and enqueue it.
* **Use cases**: Shortest path in unweighted graphs, peer-to-peer networks, and social network crawlers.
* **Time Complexity**: $O(V + E)$, where $V$ is the number of vertices and $E$ is the number of edges.

### Depth-First Search (DFS)
* **Step-by-step explanation**:
    1. Initialize a "visited" set.
    2. Starting from the source, recursively visit each unvisited neighbor.
    3. Mark each visited node to avoid cycles.
    4. Backtrack when no unvisited neighbors remain.
* **Use cases**: Cycle detection, topological sorting, and solving puzzles (like mazes).
* **Time Complexity**: $O(V + E)$.

## D. Experimental Results
The following execution times (in nanoseconds) were recorded across different graph sizes:

| Graph Size | BFS Time (ns) | DFS Time (ns) | Result |
| :--- | :--- | :--- | :--- |
| 10 Vertices | 588,100 | 18,800 | DFS was faster |
| 30 Vertices | 175,900 | 71,600 | DFS was faster |
| 100 Vertices | 628,800 | 268,900 | DFS was faster |

### Observations and Patterns
In this specific experiment, DFS was faster than BFS. However, this does not mean DFS is always faster. Both algorithms have the same theoretical time complexity O(V + E). The measured difference may be caused by queue operations, recursion behavior, JVM warm-up, system performance, and the specific graph structure.

## E. Screenshots

### Program Output Part 1: Small Graph Results

![Program Output Part 1](docs/screenshots/result1.png)

### Program Output Part 2: Medium Graph, Large Graph and Final Performance Results

![Program Output Part 2](docs/screenshots/result2.png)

## F. Reflection Section
Through this implementation, I gained a deeper understanding of how graph representations influence algorithm efficiency. I learned that while both BFS and DFS share the same time complexity, they are used for very different purposes: BFS for breadth/proximity and DFS for depth/connectivity.

The main challenge was ensuring the adjacency list correctly handled **undirected** edges while preventing infinite loops during traversal by accurately managing the "visited" status. Implementing the performance experiment highlighted how external factors like JVM initializations or data structure overhead (like the Queue used in BFS) can create significant variations in nano-time measurements for smaller datasets.