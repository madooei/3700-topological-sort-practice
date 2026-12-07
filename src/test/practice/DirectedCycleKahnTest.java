package practice;

import graph.Graph;

/** Runs the directed cycle scenarios against the solution with Kahn's algorithm. */
public class DirectedCycleKahnTest extends DirectedCycleTest {

  @Override
  protected <V> boolean hasCycle(Graph<V> graph) {
    return DirectedCycleKahn.hasCycle(graph);
  }
}
