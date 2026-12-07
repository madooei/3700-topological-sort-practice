# Topological Sort — Practice

One practice problem on topological sort: decide whether a directed graph has a cycle in $O(|V| + |E|)$ time. The problem has two solutions, one with Kahn's algorithm and one with a depth-first search. Both solutions run against the same JUnit scenarios, and each has its own demo.

## Prerequisites

- JDK 17+ (JUnit 6 requires it).
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      graph/
        Graph.java                    # unchanged copy of the Graph ADT
        AdjacencyListGraph.java       # unchanged copy of the graph chapter's implementation
      map/
        Map.java                      # unchanged copy of the course Map ADT
        HashMap.java                  # unchanged copy of the course hash table
      queue/
        Queue.java                    # unchanged copy of the course Queue ADT
        LinkedQueue.java              # unchanged copy of the course linked queue
      set/
        Set.java                      # unchanged copy of the course Set ADT
        HashSet.java                  # unchanged copy of the course hash set
      practice/
        DirectedCycleKahn.java        # cycle in a directed graph, with Kahn's algorithm
        DirectedCycleDepthFirst.java  # cycle in a directed graph, with a depth-first search
      demo/                           # one demo per solution class
        DirectedCycleKahnDemo.java
        DirectedCycleDepthFirstDemo.java
    test/
      practice/
        DirectedCycleTest.java        # the scenarios, written once
        DirectedCycleKahnTest.java
        DirectedCycleDepthFirstTest.java
  scripts/
    test.sh                           # compile and run the JUnit tests
    run.sh                            # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh practice.DirectedCycleKahnTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.DirectedCycleKahnDemo` — compiles everything and runs that one demo. Every solution class has its own demo, `<Class>Demo`.

## Contents

- `practice.DirectedCycleKahn` — `hasCycle` runs Kahn's algorithm, counts the vertices it takes out, and returns true if the count is less than the number of vertices.
- `practice.DirectedCycleDepthFirst` — `hasCycle` runs a depth-first search that keeps the vertices on the current path in a set, and returns true when an edge leads to a vertex on the path.
- `practice.DirectedCycleTest` — the scenarios, written once. `DirectedCycleKahnTest` and `DirectedCycleDepthFirstTest` run them against one solution each.
- `demo.DirectedCycleKahnDemo` and `demo.DirectedCycleDepthFirstDemo` — each runs one solution on the four examples from the problem.
- `graph.Graph<V>` and `graph.AdjacencyListGraph<V>` — unchanged copies of the graph chapter's classes. The problem takes a `Graph`.
- `map.Map<K, V>` and `map.HashMap<K, V>` — unchanged copies of the course's map. Kahn's algorithm keeps the in-degree of each vertex in one.
- `queue.Queue<T>` and `queue.LinkedQueue<T>` — unchanged copies of the course's queue. Kahn's algorithm keeps the ready vertices in one.
- `set.Set<T>` and `set.HashSet<T>` — unchanged copies of the course's hash set. The depth-first search keeps the visited vertices and the vertices on the path in two of them.
