/*
Mariane Alidio
w19740405
*/

package algorithm.coursework;

import java.util.*;

public class Graph {

    private Map<Integer, List<Edge>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }
public void addEdgesFromFile(Scanner s) {
    while (s.hasNextInt()) {
        int source = s.nextInt();
        int target = s.nextInt();
        int capacity = s.nextInt();
        addEdge(source, target, capacity);
    }
}

    public void addEdge(int source, int target, int capacity) {
        if (!adjList.containsKey(source)) {
            adjList.put(source, new ArrayList<Edge>());
        }
        Edge edge = new Edge(source, target, capacity);
        adjList.get(source).add(edge);
    }
    
    public List<Edge> getEdgesFrom(int node) {
        if (adjList.containsKey(node)) {
            return adjList.get(node);
        } else {
            return new ArrayList<Edge>();
        }
    }

    public List<Integer> getNodes() {
        return new ArrayList<Integer>(adjList.keySet());
    }
}
