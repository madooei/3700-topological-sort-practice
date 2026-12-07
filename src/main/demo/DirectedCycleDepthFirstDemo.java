package demo;

import graph.AdjacencyListGraph;
import graph.Graph;
import practice.DirectedCycleDepthFirst;

/** A demo of DirectedCycleDepthFirst on the four examples of the problem. */
public final class DirectedCycleDepthFirstDemo {

  private DirectedCycleDepthFirstDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    // Example 1: a directed triangle. Expect true.
    int[][] triangle = {{0, 1}, {1, 2}, {2, 0}};
    print("Example 1", 3, triangle);

    // Example 2: no edge leads back to 0. Expect false.
    int[][] noEdgeBack = {{0, 1}, {0, 2}, {1, 2}};
    print("Example 2", 3, noEdgeBack);

    // Example 3: the graph of courses. Expect false.
    int[][] courses = {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 3}, {3, 5}, {5, 4}};
    print("Example 3", 6, courses);

    // Example 4: the edge between 1 and 4 turned around. Expect true.
    int[][] turned = {{0, 1}, {0, 2}, {1, 3}, {4, 1}, {2, 3}, {3, 5}, {5, 4}};
    print("Example 4", 6, turned);
  }

  // Builds the graph on the vertices 0 through vertexCount - 1 with the given
  // edges, and prints whether it has a cycle.
  private static void print(String name, int vertexCount, int[][] edges) {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex < vertexCount; vertex++) {
      graph.addVertex(vertex);
    }
    for (int[] edge : edges) {
      graph.addEdge(edge[0], edge[1]);
    }
    System.out.println(name + " has a cycle: " + DirectedCycleDepthFirst.hasCycle(graph));
  }
}
