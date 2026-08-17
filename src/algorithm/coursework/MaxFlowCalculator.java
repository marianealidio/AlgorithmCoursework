/*
Mariane Alidio
w19740405
*/

package algorithm.coursework;

import java.util.*;

public class MaxFlowCalculator {

    private Graph graph;

    public MaxFlowCalculator(Graph graph) {
        this.graph = graph;
    }

    private boolean bfs(int source, int sink, Map<Integer, Edge> parentMap) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.offer(source);
        visited.add(source);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            List<Edge> edges = graph.getEdgesFrom(current);

            for (Edge e : edges) {
                int next = e.target;
                if (e.remainingCapacity() > 0 && !visited.contains(next)) {
                    visited.add(next);
                    parentMap.put(next, e);
                    queue.offer(next);
                    if (next == sink) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int maxFlow(int source, int sink) {
        int totalFlow = 0;
        Map<Integer, Edge> parentMap = new HashMap<>();

        while (bfs(source, sink, parentMap)) {
            int bottleneck = Integer.MAX_VALUE;
            int current = sink;

            while (current != source) {
                Edge e = parentMap.get(current);
                bottleneck = Math.min(bottleneck, e.remainingCapacity());
                current = e.source;
            }

            current = sink;
            while (current != source) {
                Edge e = parentMap.get(current);
                e.addFlow(bottleneck);
                current = e.source;
            }

            totalFlow += bottleneck;
            parentMap.clear();
        }

        return totalFlow;
    }
}
