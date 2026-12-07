package practice;

import graph.Graph;

/** Runs the directed cycle scenarios against the solution with the depth-first search. */
public class DirectedCycleDepthFirstTest extends DirectedCycleTest {

  @Override
  protected <V> boolean hasCycle(Graph<V> graph) {
    return DirectedCycleDepthFirst.hasCycle(graph);
  }
}
