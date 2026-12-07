package practice;

import graph.Graph;
import set.HashSet;
import set.Set;

/** Practice problem: decide whether a directed graph has a cycle, with a depth-first search. */
public final class DirectedCycleDepthFirst {

  private DirectedCycleDepthFirst() {
    // This class should not be instantiated!
  }

  // Returns true if graph has a cycle. Assumes graph is not null.
  public static <V> boolean hasCycle(Graph<V> graph) {
    Set<V> visited = new HashSet<>();
    Set<V> onPath = new HashSet<>();
    for (V vertex : graph.vertices()) {
      if (!visited.contains(vertex) && search(graph, vertex, visited, onPath)) {
        return true;
      }
    }
    return false;
  }

  // Searches from vertex and returns true if the search finds an edge to a
  // vertex on the path, which closes a cycle.
  private static <V> boolean search(Graph<V> graph, V vertex, Set<V> visited, Set<V> onPath) {
    visited.add(vertex);
    onPath.add(vertex);
    for (V neighbor : graph.neighbors(vertex)) {
      if (onPath.contains(neighbor)) {
        return true;
      }
      if (!visited.contains(neighbor) && search(graph, neighbor, visited, onPath)) {
        return true;
      }
    }
    onPath.remove(vertex);
    return false;
  }
}
