package practice;

import graph.Graph;
import map.HashMap;
import map.Map;
import queue.LinkedQueue;
import queue.Queue;

/** Practice problem: decide whether a directed graph has a cycle, with Kahn's algorithm. */
public final class DirectedCycleKahn {

  private DirectedCycleKahn() {
    // This class should not be instantiated!
  }

  // Returns true if graph has a cycle. Assumes graph is not null.
  public static <V> boolean hasCycle(Graph<V> graph) {
    Map<V, Integer> inDegree = new HashMap<>();
    for (V vertex : graph.vertices()) {
      inDegree.put(vertex, 0);
    }
    for (V vertex : graph.vertices()) {
      for (V neighbor : graph.neighbors(vertex)) {
        inDegree.put(neighbor, inDegree.get(neighbor) + 1);
      }
    }

    Queue<V> ready = new LinkedQueue<>();
    for (V vertex : graph.vertices()) {
      if (inDegree.get(vertex) == 0) {
        ready.enqueue(vertex);
      }
    }

    int count = 0;
    while (!ready.isEmpty()) {
      V vertex = ready.front();
      ready.dequeue();
      count++;
      for (V neighbor : graph.neighbors(vertex)) {
        inDegree.put(neighbor, inDegree.get(neighbor) - 1);
        if (inDegree.get(neighbor) == 0) {
          ready.enqueue(neighbor);
        }
      }
    }
    return count < graph.numVertices();
  }
}
