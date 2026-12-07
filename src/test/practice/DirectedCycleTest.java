package practice;

import graph.AdjacencyListGraph;
import graph.Graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for deciding whether a directed graph has a cycle. The scenarios are
 * written once here; each solution gets its own subclass that says which class
 * to call, so you can run the suite for one solution at a time.
 */
public abstract class DirectedCycleTest {

  // Calls the solution under test.
  protected abstract <V> boolean hasCycle(Graph<V> graph);

  // Builds a directed graph on the vertices 0 through vertexCount - 1,
  // adding each edge {from, to} as an edge from from to to.
  private static Graph<Integer> directed(int vertexCount, int[][] edges) {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex < vertexCount; vertex++) {
      graph.addVertex(vertex);
    }
    for (int[] edge : edges) {
      graph.addEdge(edge[0], edge[1]);
    }
    return graph;
  }

  @Test
  public void emptyGraphHasNoCycle() {
    assertFalse(hasCycle(new AdjacencyListGraph<Integer>()));
  }

  @Test
  public void loneVertexHasNoCycle() {
    int[][] edges = {};
    assertFalse(hasCycle(directed(1, edges)));
  }

  @Test
  public void oneEdgeIsNotACycle() {
    int[][] edges = {{0, 1}};
    assertFalse(hasCycle(directed(2, edges)));
  }

  @Test
  public void twoEdgesInOppositeDirectionsAreACycle() {
    int[][] edges = {{0, 1}, {1, 0}};
    assertTrue(hasCycle(directed(2, edges)));
  }

  @Test
  public void chainHasNoCycle() {
    int[][] edges = {{0, 1}, {1, 2}, {2, 3}};
    assertFalse(hasCycle(directed(4, edges)));
  }

  @Test
  public void triangleIsACycle() {
    int[][] edges = {{0, 1}, {1, 2}, {2, 0}};
    assertTrue(hasCycle(directed(3, edges)));
  }

  @Test
  public void triangleWithoutAnEdgeBackHasNoCycle() {
    // Example 2: an edge reaches 2 twice, but no edge leads back to 0.
    int[][] edges = {{0, 1}, {0, 2}, {1, 2}};
    assertFalse(hasCycle(directed(3, edges)));
  }

  @Test
  public void diamondHasNoCycle() {
    int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
    assertFalse(hasCycle(directed(4, edges)));
  }

  @Test
  public void edgeToAVertexFinishedByAnEarlierSearchIsNotACycle() {
    // Vertex 0 is added first, so a search from 0 is done before 1 is reached.
    int[][] edges = {{1, 0}};
    assertFalse(hasCycle(directed(2, edges)));
  }

  @Test
  public void courseGraphHasNoCycle() {
    int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 3}, {3, 5}, {5, 4}};
    assertFalse(hasCycle(directed(6, edges)));
  }

  @Test
  public void courseGraphWithAnEdgeTurnedAroundHasACycle() {
    // The edge 1 -> 4 is now 4 -> 1, which closes the cycle 1, 3, 5, 4.
    int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {4, 1}, {2, 3}, {3, 5}, {5, 4}};
    assertTrue(hasCycle(directed(6, edges)));
  }

  @Test
  public void cycleReachedFromAVertexOutsideItIsFound() {
    int[][] edges = {{0, 1}, {1, 2}, {2, 1}};
    assertTrue(hasCycle(directed(3, edges)));
  }

  @Test
  public void cycleInASecondComponentIsFound() {
    int[][] edges = {{0, 1}, {2, 3}, {3, 4}, {4, 2}};
    assertTrue(hasCycle(directed(5, edges)));
  }

  @Test
  public void stringVerticesWork() {
    Graph<String> graph = new AdjacencyListGraph<>();
    graph.addVertex("a");
    graph.addVertex("b");
    graph.addVertex("c");
    graph.addEdge("a", "b");
    graph.addEdge("b", "c");
    graph.addEdge("c", "a");
    assertTrue(hasCycle(graph));
  }
}
